package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.repository.ActorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ActorService {

    @Inject
    private ActorRepository ar;

    public void crearActor(Actor actor){
        this.ar.crearActor(actor);
    }

    public Actor buscarActor(Integer id){
        return this.ar.buscarActor(id);
    }
}
