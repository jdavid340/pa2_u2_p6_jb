package ec.edu.uce.app;

import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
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

            Estudiante e1=new Estudiante();
            
        @Override
        public int run(String... args) {

            e1.setNombre("David");
            e1.setFechaNacimiento(LocalDate.of(2000, 2, 24));
            e1.setApellido("Silva");
            e1.setGenero("M");
            e1.setCedula("1122334455");
            System.out.println("Conexion a base de datos");

            estudianteService.guardar(e1);
        

            Estudiante estudianteBuscado =estudianteService.buscarPorId(7);
            System.out.println(estudianteBuscado.getNombre());
            System.out.println(estudianteBuscado.getApellido());
            estudianteBuscado.setNombre("Josue");
            estudianteService.actualizar(estudianteBuscado);

            //estudianteService.consultarPorNombre("David").forEach(System.out::println);
            System.out.println(estudianteService.consultarPorCedula("1122334455")); 
            return 0;
        }
    }

}

