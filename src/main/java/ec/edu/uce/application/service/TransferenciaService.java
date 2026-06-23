package ec.edu.uce.application.service;

import java.math.BigDecimal;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TransferenciaService {
    @Inject
    private CuentaBancariaRepository cr;

    @Inject
    private TransferenciaRepository transferenciaRepo;

    public void hacerTransferencia(String numeroCuentaOrigen, String numeroCuentaDestino, BigDecimal monto) {
        CuentaBancaria origen = cr.seleccionarPorNumero(numeroCuentaOrigen);

        CuentaBancaria destino = cr.seleccionarPorNumero(numeroCuentaDestino);

        if (origen.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }
        
        origen.setSaldo(origen.getSaldo().subtract(monto));
        destino.setSaldo(destino.getSaldo().add(monto));

        cr.actualizar(origen);
        cr.actualizar(destino);

        Transferencia transferencia = new Transferencia();
        transferencia.setCuentaOrigen(origen);
        transferencia.setCuentaDestino(destino);
        transferencia.setMonto(monto);

        transferenciaRepo.insertar(transferencia);
    }
}
