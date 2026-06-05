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

            System.out.println("=== Buscar por nombre ===");
            profesorService.buscarPorNombre("David")
                    .forEach(System.out::println);

            System.out.println("\n=== Buscar por rango de salario ===");
            profesorService.buscarPorRangoSalario(1000.0, 2000.0)
                    .forEach(System.out::println);

            System.out.println("\n=== Contar profesores ===");
            System.out.println("Total profesores: "
                    + profesorService.contarProfesores());
            return 0;
        }

    }
}
