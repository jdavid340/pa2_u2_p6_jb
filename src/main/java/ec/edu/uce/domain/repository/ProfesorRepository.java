package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

    public void crear(Profesor estudiante);

    public Profesor seleccionarPorId(Integer id);

    public void actualizar(Profesor estudiante);

    public void eliminar(Integer id);

    public List<Profesor> profesoresConSalarioMayor(double valor);

    public List<Profesor> buscarPorInicialApellido(String letra);

    public double totalPagoSalario();

    public List<Profesor> buscarPorDominioCorreo(String dominio);

    public Profesor obtenerProfesorMejorPagado();

    public Double salarioPromedio();

    // NativeQuerys
    List<Profesor> buscarPorSalarioExacto(Double salario);

    List<Profesor> top3Salarios();

    List<Profesor> ordenarPorApellidoAsc();

    List<Profesor> buscarPorNombre(String nombre);

    List<Profesor> buscarPorRangoSalario(Double minimo, Double maximo);

    Long contarProfesores();
}
