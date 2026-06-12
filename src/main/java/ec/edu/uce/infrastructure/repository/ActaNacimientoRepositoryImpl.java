package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.ActaNacimiento;
import ec.edu.uce.domain.repository.ActaNacimientoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ActaNacimientoRepositoryImpl implements ActaNacimientoRepository{

    @Inject
    private EntityManager em;

    @Override
    public void crearActa(ActaNacimiento actaNacimiento) {
       this.em.persist(actaNacimiento);
    }

}
