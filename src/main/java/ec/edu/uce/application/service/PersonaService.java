package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Persona;
import ec.edu.uce.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PersonaService {

    @Inject
    private PersonaRepository ps;

    public void crearPersona(Persona persona){
        this.ps.crearPersona(persona);
    }
}
