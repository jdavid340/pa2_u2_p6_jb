package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorSevice {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor estudiante) {
        this.profesorRepository.crear(estudiante);
    }

    public Profesor buscarPorId(Integer id) {
        return this.profesorRepository.seleccionarPorId(id);
    }

    public void actualizar(Profesor estudiante) {
        this.profesorRepository.actualizar(estudiante);
    }

    public void eliminar(Integer id) {
        this.profesorRepository.eliminar(id);
    }

    public List<Profesor> profesoresConSalarioMayor(double valor) {
        return profesorRepository.profesoresConSalarioMayor(valor);
    }

    public List<Profesor> buscarPorInicialApellido(String letra) {
        return profesorRepository.buscarPorInicialApellido(letra);
    }

    public Double totalPagado() {
        return profesorRepository.totalPagoSalario();
    }

    public List<Profesor> buscarPorDominioCorreo(String dominio) {
        return profesorRepository.buscarPorDominioCorreo(dominio);

    }

    public Profesor obtenerProfesorMejorPagado() {
        return profesorRepository.obtenerProfesorMejorPagado();

    }

    public Double salarioPromedio() {
        return profesorRepository.salarioPromedio();
    }

    //NativeQuerys
    public List<Profesor> buscarPorSalarioExacto(Double salario) {
        return this.profesorRepository.buscarPorSalarioExacto(salario);
    }

    public List<Profesor> top3Salarios() {
        return this.profesorRepository.top3Salarios();
    }

    public List<Profesor> ordenarPorApellidoAsc() {
        return this.profesorRepository.ordenarPorApellidoAsc();
    }

    public List<Profesor> buscarPorNombre(String nombre) {
        return this.profesorRepository.buscarPorNombre(nombre);
    }

    public List<Profesor> buscarPorRangoSalario(Double minimo, Double maximo) {
        return this.profesorRepository.buscarPorRangoSalario(minimo, maximo);
    }

    public Long contarProfesores() {
        return this.profesorRepository.contarProfesores();
    }

}
