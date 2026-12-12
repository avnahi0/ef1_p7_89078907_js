package eva.p7.js.concesionaria.infraestructure.persistence.repository;

import eva.p7.js.concesionaria.domain.model.Auditoria;
import eva.p7.js.concesionaria.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Override
    public void crearAuditoria(Auditoria auditoria) {
        System.out.println( "[Auditoria] -> " + auditoria);
    }

}
