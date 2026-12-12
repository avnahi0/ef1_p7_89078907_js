package ec.edu.uce.pa.est.e2.pedido.infraestructure.interceptor;

import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.Arrays;

import ec.edu.uce.pa.est.e2.pedido.domain.model.Auditoria;
import ec.edu.uce.pa.est.e2.pedido.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
public class MedirTiempoInterceptor {

    @Inject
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
        auditoria.setArgumentos(Arrays.toString(context.getParameters()));

        this.auditoriaRepository.crearAuditoria(auditoria);

        return resultado;
    }

}
