package ec.edu.uce.app;

import ec.edu.uce.application.service.ProfesorSevice;
import ec.edu.uce.domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProfesorSevice profesorService;

        @Override
        public int run(String... args) {

            Profesor p1 = new Profesor();

            p1.setNombre("Carlos");
            p1.setApellido("Mendoza");
            p1.setEmail("carlos.mendoza@uce.edu.ec");
            p1.setTelefono("0999999999");
            p1.setSalario(1200.50);

            System.out.println("Conexión a base de datos");

            profesorService.guardar(p1);
         
            Profesor profesorBuscado = profesorService.buscarPorId(1);

            System.out.println(profesorBuscado.getNombre());
            System.out.println(profesorBuscado.getApellido());

            profesorBuscado.setNombre("Carlos Actualizado");

            profesorService.actualizar(profesorBuscado);
        
          //  profesorService.eliminar(2);

            return 0;
        }

    }
}
