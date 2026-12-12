package ec.edu.uce.pa.est.e2.pedido.infraestructure.extension;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class DescuentoVIP implements Descuento{

    @Override
    public Double calcularDescuento(Double precio) {

        return precio - (0.1 * precio);
    }

}
