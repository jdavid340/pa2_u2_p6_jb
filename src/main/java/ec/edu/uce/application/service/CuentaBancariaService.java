package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CuentaBancariaService {

    @Inject
    private CuentaBancariaRepository cbr;

    public void crearCuenta(CuentaBancaria cuentaBancaria){
        this.cbr.insertar(cuentaBancaria);
    }

    public CuentaBancaria buscarCuenta(String cuenta){
        return this.cbr.seleccionarPorNumero(cuenta);
    }
}
