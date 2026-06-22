package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.repository.ActorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ActorRepositoryImpl implements ActorRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crearActor(Actor pais) {
        this.em.persist(pais);
    }

    @Override
    public Actor buscarActor(Integer id) {
        return this.em.find(Actor.class, id);
    }

}
