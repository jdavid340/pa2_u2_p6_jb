package ec.edu.uce.app;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Materia;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {
    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private AlumnoService as;

        @Override
        public int run(String... args) {

            Materia m1 = new Materia();
            m1.setNombre("Matemáticas");
            m1.setNumCreditos(5);

            Materia m2 = new Materia();
            m2.setNombre("Física");
            m2.setNumCreditos(4);

            Alumno a1 = new Alumno();
            a1.setNombre("Erick Pazmiño");

            List<Materia> materias=new ArrayList<>();
            a1.setMaterias(materias);

            this.as.crearAlumno(a1);

            return 0;
        }

    }
}
