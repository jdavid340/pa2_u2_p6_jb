package ec.edu.uce.app;

import ec.edu.uce.application.service.ProfesorSevice;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProfesorSevice profesorService;

        @Override
        public int run(String... args) {

            profesorService.buscarPorInicialApellido("M").forEach(System.out::println);
            profesorService.profesoresConSalarioMayor(1300).forEach(System.out::println);
            System.out.println("Pago total: "+profesorService.totalPagado());

            return 0;
        }

    }
}
