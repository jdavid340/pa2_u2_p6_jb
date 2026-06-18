package ec.edu.uce.app;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ActorService;
import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.model.Pelicula;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ActorService ps;

        @Override
        public int run(String... args) {

            Actor actor1 = new Actor();
            actor1.setNombre("Leonardo DiCaprio");
            actor1.setNacionalidad("Estadounidense");
            actor1.setFechaNacimiento(LocalDate.of(1974, 11, 11));

            Actor actor2 = new Actor();
            actor2.setNombre("Kate Winslet");
            actor2.setNacionalidad("Británica");
            actor2.setFechaNacimiento(LocalDate.of(1975, 10, 5));

            Pelicula pelicula1 = new Pelicula();
            pelicula1.setTitulo("Titanic");
            pelicula1.setGenero("Romance / Drama");
            pelicula1.setFechaEstreno(LocalDate.of(1997, 12, 19));
            pelicula1.setDuracionMinutos(194);

            Pelicula pelicula2 = new Pelicula();
            pelicula2.setTitulo("Inception");
            pelicula2.setGenero("Ciencia ficción");
            pelicula2.setFechaEstreno(LocalDate.of(2010, 7, 16));
            pelicula2.setDuracionMinutos(148);

            List<Pelicula> peliculas= new ArrayList<>();

            peliculas.add(pelicula1);
            peliculas.add(pelicula2);

            actor1.setPeliculas(peliculas);

            this.ps.crearActor(actor1);

            return 0;
        }

    }
}
