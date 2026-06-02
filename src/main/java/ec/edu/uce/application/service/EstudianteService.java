package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {
    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante){
        this.estudianteRepository.crear(estudiante);
    }

    public Estudiante buscarPorId(Integer id) {
        return this.estudianteRepository.seleccionarPorId(id);
    }

    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.actualizar(estudiante);
    }

    public void eliminar(Integer id) {
        this.estudianteRepository.eliminar(id);
    }

    public List<Estudiante> buscarTodos(){
        return this.estudianteRepository.seleccionarTodos();
    }

    public List<Estudiante> consultarPorNombre(String nombre){
        return this.estudianteRepository.buscarNombre(nombre);
    }

    public Estudiante consultarPorCedula(String cedula){
        return this.estudianteRepository.seleccionarPorCedula(cedula);
    }

    public List<Estudiante> buscarPorGeneroTyped(String genero){
        return this.estudianteRepository.seleccionarPorGeneroTyped(genero);
    }

    public List<Estudiante> buscarPorGenero(String genero){
        return this.estudianteRepository.seleccionarPorGenero(genero);
    }

    public List<Estudiante> buscarPorRangoFechas(LocalDate inicio, LocalDate fin){
        return this.estudianteRepository.seleccionarPorRangoFechas(inicio, fin);
    }

    public Long contarEstudiantes(){
        return this.estudianteRepository.contarEstudiantes();
    }

    public List<Estudiante> seleccionarTodosNative(){
        return this.estudianteRepository.seleccionarTodosNative();
    }

    //Criteria Api Query
    public List<Estudiante> seleccionarTodos(){
        return this.estudianteRepository.seleccionarTodosCriteria();
    }

    public List<Estudiante> buscarPorNombre(String nombre){
        return this.estudianteRepository.seleccionarPorNombreCriteria(nombre);
    }

    public List<Estudiante> selecionarPorNombreApellido(String nombre, String apellido) {
        return this.estudianteRepository.selecionarPorNombreApellido(nombre, apellido);
    }
}
