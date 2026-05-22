package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void crear(Profesor profesor) {
        this.entityManager.persist(profesor);
    }

    @Override
    public Profesor seleccionarPorId(Integer id) {
        return this.entityManager.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.entityManager.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
        Profesor profesor = this.entityManager.find(Profesor.class, id);
        this.entityManager.remove(profesor);
    }

}
