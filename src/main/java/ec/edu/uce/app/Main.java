package ec.edu.uce.app;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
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

        @Inject
        private EmpleadoService es;

        @Override
        public int run(String... args) {

            Ciudadano c1 = new Ciudadano();

            c1.setNombre("SEBAS");
            c1.setFechaNacimiento(LocalDateTime.now());

          //  cs.crearCiudadano(c1);

            System.out.println("ID: " + c1.getId());

            c1.setNombre("Pepito");

            Empleado e1 = new Empleado();
            e1.setCiudadano(c1);
            e1.setFechaIngreso(LocalDateTime.now());
            e1.setSalario(null);

            es.crearEmpleado(e1);

            return 0;
        }

    }
}
