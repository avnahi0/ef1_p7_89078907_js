package eva.p7.js.concesionaria.infraestructure.Interceptor;

import java.time.LocalDateTime;

import eva.p7.js.concesionaria.domain.model.Auditoria;
import eva.p7.js.concesionaria.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.InvocationContext;

@ApplicationScoped
public class MedirTiempoInterceptor {

    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object interceptar(InvocationContext context) throws Exception {

        Long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        Long fin = System.currentTimeMillis();

        System.out.println("El tiempo de ejecución del método " + context.getMethod().getName() + " es de "
                + (fin - inicio) + " ms");

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setTiempoEjecucionMs((fin - inicio));
        auditoria.setFechaHoraEjecucion(LocalDateTime.now());
        
        this.auditoriaRepository.crearAuditoria(auditoria);

        return resultado;
    }
}
