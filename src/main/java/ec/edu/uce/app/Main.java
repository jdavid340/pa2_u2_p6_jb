package ec.edu.uce.app;

import java.math.BigDecimal;

import ec.edu.uce.application.service.CuentaBancariaService;
import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.CuentaBancaria;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {
    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private TransferenciaService ts;

        @Inject
        private CuentaBancariaService cbs;

        @Override
        public int run(String... args) {

            // CuentaBancaria c1 = new CuentaBancaria();
            // c1.setNumero("123456");
            // c1.setSaldo(new BigDecimal("1000"));

            // CuentaBancaria c2 = new CuentaBancaria();
            // c2.setNumero("654321");
            // c2.setSaldo(new BigDecimal("500"));

            // cbs.crearCuenta(c1);
            // cbs.crearCuenta(c2);

            System.out.println("Cuentas antes:");
            CuentaBancaria c1 = this.cbs.buscarCuenta("123456");
            CuentaBancaria c2 = this.cbs.buscarCuenta("654321");

            System.out.println("Cuenta 1: " + c1.getSaldo());
            System.out.println("Cuenta 2: " + c2.getSaldo());

            ts.hacerTransferencia("123456", "654321", new BigDecimal("100"));

            c1 = this.cbs.buscarCuenta("123456");
            c2 = this.cbs.buscarCuenta("654321");

            System.out.println("Cuentas despues:");
            System.out.println("Cuenta 1: " + c1.getSaldo());
            System.out.println("Cuenta 2: " + c2.getSaldo());

            return 0;
        }

    }
}
