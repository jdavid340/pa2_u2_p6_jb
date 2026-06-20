package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AlumnoService {

    @Inject
    private AlumnoRepository ar;

    public void crearAlumno(Alumno alumno){
        this.ar.crearAlumno(alumno);
    }

    public Alumno buscarAlumnoId(Integer id){
        return this.ar.buscarPorId(id);
    }
}
