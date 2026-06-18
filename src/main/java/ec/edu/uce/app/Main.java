package ec.edu.uce.app;

import java.util.List;

import ec.edu.uce.application.service.PaisService;
import ec.edu.uce.domain.model.Ciudad;
import ec.edu.uce.domain.model.Pais;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private PaisService ps;

        @Override
        public int run(String... args) {

            Pais ecuador = new Pais();
            ecuador.setNombre("Ecuador");
            ecuador.setContinente("América");
            ecuador.setIdiomaOficial("Español");

            Ciudad quito = new Ciudad();
            quito.setNombre("Quito");
            quito.setCodigoPostal("170150");
            quito.setPais(ecuador);

            Ciudad guayaquil = new Ciudad();
            guayaquil.setNombre("Guayaquil");
            guayaquil.setCodigoPostal("090150");
            guayaquil.setPais(ecuador);

            ecuador.setCiudades(List.of(quito, guayaquil));

            this.ps.crearPais(ecuador);
            
            return 0;
        }

    }
}
