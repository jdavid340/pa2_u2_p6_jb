package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {

    public void crear(Profesor estudiante);

    public Profesor seleccionarPorId(Integer id);

    public void actualizar(Profesor estudiante);

    public void eliminar(Integer id);
}
