package ec.edu.uce.app;

import java.time.LocalDate;

import ec.edu.uce.application.service.ActaNacimientoService;
import ec.edu.uce.application.service.PersonaService;
import ec.edu.uce.domain.model.ActaNacimiento;
import ec.edu.uce.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import jakarta.inject.Inject;

public class Main {

    public static void main(String[] args) throws Exception {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private PersonaService ps;

        @Inject
        private ActaNacimientoService ans;

        @Override
        public int run(String... args) {

            Persona persona = new Persona();
            persona.setNombre("Juan");
            persona.setApellido("Pérez");
            persona.setFechaNacimiento(LocalDate.of(2000, 5, 10));
            persona.setDireccion("Quito");

            //this.ps.crearPersona(persona);

            ActaNacimiento acta = new ActaNacimiento();
            acta.setNumero("ACT-003");
            acta.setFechaEmision(LocalDate.now());
            acta.setPersona(persona);

            this.ans.crearActa(acta);
            return 0;
        }

    }
}
