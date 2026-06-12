package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Persona;
import ec.edu.uce.domain.repository.PersonaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PersonaRepositoryImpl implements PersonaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crearPersona(Persona persona) {
        this.em.persist(persona);
    }

}
