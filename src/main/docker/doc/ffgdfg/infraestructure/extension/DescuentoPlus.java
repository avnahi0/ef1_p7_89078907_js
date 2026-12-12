package ec.edu.uce.pa.est.e2.pedido.infraestructure.extension;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class DescuentoPlus implements Descuento{

    @Override
    public Double calcularDescuento(Double precio) {

        return precio - (0.5 * precio);
    }

}
