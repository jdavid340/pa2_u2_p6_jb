package ec.edu.uce.infrastructure.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {
        return this.em.find(Estudiante.class, id);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.em.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {
        Estudiante estudiante = this.em.find(Estudiante.class, id);
        this.em.remove(estudiante);

    }

    @Override
    public List<Estudiante> seleccionarTodos() {
        TypedQuery<Estudiante> query = em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> buscarNombre(String nombre) {
        TypedQuery<Estudiante> query = em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre=:nombre",
                Estudiante.class);
        query.setParameter("nombre", nombre);
        return query.getResultList();
    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {
        TypedQuery<Estudiante> query = em.createQuery("SELECT e FROM Estudiante e WHERE cedula=:cedula",
                Estudiante.class);
        query.setParameter("cedula", cedula);
        // return query.getSingleResult();
        // return query.getResultList().get(0);
        return query.getResultList().getFirst();
    }

    @Override
    public List<Estudiante> seleccionarPorGenero(String genero) {
        Query query = this.em.createNamedQuery("Estudiante.buscarPorGenero");
        query.setParameter("genero", genero);
        return (List<Estudiante>) query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorGeneroTyped(String genero) {
        TypedQuery<Estudiante> query = this.em.createNamedQuery("Estudiante.buscarPorGenero", Estudiante.class);
        query.setParameter("genero", genero);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorRangoFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        TypedQuery<Estudiante> query = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);
        query.setParameter("inicio", fechaInicio);
        query.setParameter("fin", fechaFin);
        return query.getResultList();
    }

    @Override
    public Long contarEstudiantes() {
        TypedQuery<Long> query = this.em.createNamedQuery("Estudiante.contar", Long.class);
        return query.getSingleResult();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarTodosNative() {
        return this.em.createNativeQuery("SELECT * FROM estudiante", Estudiante.class)
            .getResultList();
    }

    @Override
    public List<Estudiante> seleccionarTodosCriteria() {
        //Crear instancia de la clase que va a ha ser la encargada d ela construccion
        CriteriaBuilder cb=this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> cq= cb.createQuery(Estudiante.class);
    
        //Definir entidades del FROM
        Root<Estudiante> estudiante = cq.from(Estudiante.class);
        
        //Definir que tipo SQL voy a trabajar SELECT
        cq.select(estudiante);

        return this.em.createQuery(cq).getResultList();
    }

    @Override
    public List<Estudiante> seleccionarPorNombreCriteria(String nombre) {
        CriteriaBuilder cb= this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> cq= cb.createQuery(Estudiante.class);

        Root<Estudiante> root= cq.from(Estudiante.class);

        //1 que voy a comparar 
        //2 contra que voy a comparar
        Predicate predicate1 = cb.equal(root.get("nombre"), nombre);
        cq.select(root)
            .where(predicate1);
        
        return this.em.createQuery(cq).getResultList();


    }

    @Override
    public List<Estudiante> selecionarPorNombreApellido(String nombre, String apellido) {
        CriteriaBuilder cb= this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> cq= cb.createQuery(Estudiante.class);
        Root<Estudiante> root= cq.from(Estudiante.class);

        //List<Predicate> predicates = new ArrayList<>;
        List<Predicate> condiciones = new ArrayList<>();

        if(nombre!=null){
            Predicate predicate1 = cb.equal(root.get("nombre"), nombre);
            condiciones.add(predicate1);
        }

        if(apellido!=null){
            Predicate predicate2 = cb.equal(root.get("apellido"), apellido);
            condiciones.add(predicate2);
        }

        cq.select(root).where(condiciones);

        return this.em.createQuery(cq).getResultList();

    }

}
