package ec.edu.uce.app;

import ec.edu.uce.application.service.ActorService;
import ec.edu.uce.application.service.PeliculaService;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ActorService as;

        @Inject
        private PeliculaService ps;

        @Override
        public int run(String... args) {

            this.as.buscarActor(1).getPeliculas().forEach(System.out::println);

            this.ps.buscarPelicula(3).getActores().forEach(System.out::println);

            return 0;
        }

    }
}
