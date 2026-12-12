package ec.edu.uce.pa.est.e2.pedido.infraestructure.interceptor;

import ec.edu.uce.pa.est.e2.pedido.application.NotificacionMailService;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor 
@Notificacion 
public class NotificacionInterceptor {

    @Inject 
    private NotificacionMailService notificacionMailService;

    @AroundInvoke 
    public Object interceptar(InvocationContext context) throws Exception{

        Object resultado = context.proceed();

        this.notificacionMailService.enviarNotificacion("[NOTIFICACIÓN]: " + context.getMethod().getName());
        

        return resultado;
    }

}
