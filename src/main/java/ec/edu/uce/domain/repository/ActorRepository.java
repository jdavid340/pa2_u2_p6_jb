package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Actor;

public interface ActorRepository {

    void crearActor(Actor pais);
    Actor buscarActor(Integer id);
}
