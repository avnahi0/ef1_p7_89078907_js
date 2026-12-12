package eva.p7.js.concesionaria.domain.repository;

import eva.p7.js.concesionaria.domain.model.Auditoria;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface AuditoriaRepository {

    public void crearAuditoria(Auditoria auditoria);
    
}
