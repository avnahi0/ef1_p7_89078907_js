package ec.edu.uce.pa.est.e2.pedido.infraestructure.persistence.repository;

import ec.edu.uce.pa.est.e2.pedido.domain.model.Auditoria;
import ec.edu.uce.pa.est.e2.pedido.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository{

    @Inject 
    private EntityManager entityManager;

    @Override
    public void crearAuditoria(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }


}
