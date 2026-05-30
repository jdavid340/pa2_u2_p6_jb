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

            LocalDate inicio= LocalDate.of(2000, 03, 01);
            LocalDate fin= LocalDate.of(2000, 06, 01);
            estudianteService.buscarPorRangoFechas(inicio, fin).forEach(System.out::println);
            
            System.out.println("El número total de estudiantes son: "+estudianteService.contarEstudiantes());

            return 0;
        }
    }

}

