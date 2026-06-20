package ec.edu.uce.app;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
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

        @Inject
        private MateriaService ms;

        @Override
        public int run(String... args) {

            // Materia m1 = new Materia();
            // m1.setNombre("Matemáticas");
            // m1.setNumCreditos(5);

            // Materia m2 = new Materia();
            // m2.setNombre("Física");
            // m2.setNumCreditos(4);

            // Alumno a1 = new Alumno();
            // a1.setNombre("Erick Pazmiño");

            // List<Materia> materias = new ArrayList<>();
            // materias.add(m2);
            // materias.add(m1);

            // a1.setMaterias(materias);

            // this.as.crearAlumno(a1);

            // Materia m3 = new Materia();
            // m3.setNombre("Programacion");
            // m3.setNumCreditos(10);

            // Alumno a2 = new Alumno();
            // a2.setNombre("Miguel Soria");

            // Alumno a3 = new Alumno();
            // a3.setNombre("Erick Kaladin Stormblessed");

            // List<Alumno> alumnos = new ArrayList<>();
            // alumnos.add(a2);
            // alumnos.add(a3);

            // m3.setAlumnos(alumnos);

            // a2.setMaterias(new ArrayList<>());
            // a3.setMaterias(new ArrayList<>());

            // a2.getMaterias().add(m3);
            // a3.getMaterias().add(m3);

            // this.ms.crearMateria(m3);


            Alumno m=this.as.buscarAlumnoId(13);

            m.getMaterias().forEach(System.out::println);
            return 0;
        }

    }
}
