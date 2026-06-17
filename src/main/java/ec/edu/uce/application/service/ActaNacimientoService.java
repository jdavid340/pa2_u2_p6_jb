package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.ActaNacimiento;
import ec.edu.uce.domain.repository.ActaNacimientoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ActaNacimientoService {

    @Inject
    private ActaNacimientoRepository anr;

    public void crearActa(ActaNacimiento actaNacimiento){
        this.anr.crearActa(actaNacimiento);
    }
}
