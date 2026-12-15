package ec.edu.uce.pa.group.u2.vehiculos.infraestructure.persistence.repository;

import ec.edu.uce.pa.group.u2.vehiculos.domain.model.Auditoria;
import ec.edu.uce.pa.group.u2.vehiculos.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    EntityManager entityManager;

    @Override
    public void insertar(Auditoria auditoria) {
        entityManager.persist(auditoria);
    }

}
