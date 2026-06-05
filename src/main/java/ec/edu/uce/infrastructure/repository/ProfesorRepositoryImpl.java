package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    EntityManager em;

    @Override
    public void crear(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor seleccionarPorId(Integer id) {
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
        Profesor profesor = this.em.find(Profesor.class, id);
        this.em.remove(profesor);
    }

    @Override
    public List<Profesor> profesoresConSalarioMayor(double valor) {
        TypedQuery<Profesor> tq = em.createQuery("SELECT p FROM Profesor p WHERE p.salario>=:salario", Profesor.class);
        tq.setParameter("salario", valor);
        return tq.getResultList();
    }

    @Override
    public List<Profesor> buscarPorInicialApellido(String letra) {
        TypedQuery<Profesor> tq = em.createQuery("SELECT p FROM Profesor p WHERE p.apellido LIKE :letra", Profesor.class);
        tq.setParameter("letra", letra + "%");
        return tq.getResultList();
    }

    @Override
    public double totalPagoSalario() {
        TypedQuery<Double> tq = em.createQuery("SELECT SUM(p.salario) FROM Profesor p", Double.class);
        return tq.getSingleResult();
    }

    @Override
    public List<Profesor> buscarPorDominioCorreo(String dominio) {
        TypedQuery<Profesor> query = this.em.createNamedQuery("Profesor.buscarPorDominioCorreo", Profesor.class);
        query.setParameter("dominio", dominio + "%");
        return query.getResultList();
    }

    @Override
    public Profesor obtenerProfesorMejorPagado() {
        TypedQuery<Profesor> query = this.em.createNamedQuery("Profesor.obtenerProfesorMejorPagado", Profesor.class);
        return query.setMaxResults(1).getSingleResult();
    }

    @Override
    public Double salarioPromedio() {
        TypedQuery<Double> query = this.em.createNamedQuery("Profesor.salarioPromedio", Double.class);
        return query.getSingleResult();
    }

    @Override
    public List<Profesor> buscarPorSalarioExacto(Double salario) {
        Query query = this.em.createNativeQuery("SELECT * FROM profesor  p WHERE p.prof_salario= :salario", Profesor.class);
        query.setParameter("salario", salario);
        return query.getResultList();
    }

    @Override
    public List<Profesor> top3Salarios() {
        return this.em.createNativeQuery("SELECT * FROM profesor p ORDER BY p.prof_salario DESC LIMIT 3", Profesor.class)
                .getResultList();
    }

    @Override
    public List<Profesor> ordenarPorApellidoAsc() {
        return this.em.createNativeQuery("SELECT * FROM profesor p ORDER BY p.prof_apellido ASC", Profesor.class)
                .getResultList();
    }

    @Override
    public List<Profesor> buscarPorNombre(String nombre) {

        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);

        Root<Profesor> profesor = cq.from(Profesor.class);

        cq.select(profesor)
                .where(cb.equal(profesor.get("nombre"), nombre));

        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Profesor> buscarPorRangoSalario(Double minimo, Double maximo) {

        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Profesor> cq = cb.createQuery(Profesor.class);

        Root<Profesor> profesor = cq.from(Profesor.class);

        cq.select(profesor)
                .where(cb.between(profesor.get("salario"), minimo, maximo));

        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public Long contarProfesores() {

        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);

        Root<Profesor> profesor = cq.from(Profesor.class);

        cq.select(cb.count(profesor));

        return this.em.createQuery(cq).getSingleResult();
    }

}
