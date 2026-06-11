package ec.edu.uce.app;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.domain.model.Ciudadano;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {
    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private CiudadanoService cs;

        @Override
        public int run(String... args) {

            Ciudadano c1=new Ciudadano();

            c1.setNombre("Juan");
            c1.setFechaNacimiento(LocalDateTime.now());

            cs.crearCiudadano(c1);

            return 0;
        }

    }
}
