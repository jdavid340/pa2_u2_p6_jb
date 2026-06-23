package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.CuentaBancaria;

public interface  CuentaBancariaRepository {
    void insertar(CuentaBancaria cuentaBancaria);

    void actualizar(CuentaBancaria cuentaBancaria);

    CuentaBancaria seleccionarPorNumero(String numero);
}
