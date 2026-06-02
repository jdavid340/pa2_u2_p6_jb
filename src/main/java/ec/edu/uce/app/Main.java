package ec.edu.uce.app;

import ec.edu.uce.application.service.EstudianteService;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) {


            estudianteService.selecionarPorNombreApellido("David",null).forEach(System.out::println);
            estudianteService.selecionarPorNombreApellido(null,null).forEach(System.out::println);;
            estudianteService.selecionarPorNombreApellido("Josue","Silva").forEach(System.out::println);;
            estudianteService.selecionarPorNombreApellido(null,"Silva").forEach(System.out::println);;
            
            return 0;
        }

    }
}
