package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Alumno;

public interface AlumnoRepository {
    void crearAlumno(Alumno alumno);

    Alumno buscarPorId(Integer id);

}
