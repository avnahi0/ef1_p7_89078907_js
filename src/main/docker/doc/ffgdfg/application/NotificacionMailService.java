package ec.edu.uce.pa.est.e2.pedido.application;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class NotificacionMailService {

    public void enviarNotificacion(String sms){
        System.out.println("Notificacion por Mail enviada con exito.\n" + sms);
    }

}
