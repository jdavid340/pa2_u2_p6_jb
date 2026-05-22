package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorSevice {
    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor estudiante){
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
}
