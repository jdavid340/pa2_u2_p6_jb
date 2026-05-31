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
        private ProfesorSevice profesorSevice;

        @Override
        public int run(String... args) {

            profesorSevice.buscarPorSalarioExacto(1300.00).forEach(System.out::println);
            profesorSevice.ordenarPorApellidoAsc().forEach(System.out::println);
            profesorSevice.top3Salarios().forEach(System.out::println);

            return 0;
        }

    }
}
