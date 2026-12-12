package eva.p7.js.concesionaria;

import java.time.LocalDate;
import java.util.Optional;

import eva.p7.js.concesionaria.aplication.VehiculoService;
import eva.p7.js.concesionaria.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private VehiculoService vehiculoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }
    @Override
    public int run(String... args) throws Exception {

        System.out.println("\n Inicio de Evalución. \n");

/* 
        //VEHICULO
         //CREATE
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca("ABC - 789");
        vehiculo.setMarca("MAZDA");
        vehiculo.setPrecio(5000.0);
        vehiculo.setAñoFabricacion("2000");
        vehiculo.setFechaRegistro(LocalDate.now());

        this.vehiculoService.guardar(vehiculo);
  
        //READ
        Optional<Vehiculo> buscarVehiculo = this.vehiculoService.buscarPorId(1);
        if (buscarVehiculo.isPresent()) {
            System.out.println("Pedido encontrado: " + buscarVehiculo.get() + "\n");
        } else {
            System.out.println("Pedido no encontrado.\n");
        }
        
        //UPDATE
        Optional<Vehiculo> vehiculo1 = this.vehiculoService.buscarPorId(1);
        if (vehiculo1.isPresent()) {
            Vehiculo vehiculoActualizado = vehiculo1.get();
            vehiculoActualizado.setPrecio(8000.00);
            this.vehiculoService.actualizar(vehiculoActualizado);
        } else {
            System.out.println("Pedido no encontrado.\n");
        }
*/
       /*  
        //DELETE
        this.vehiculoService.eliminar(1);
    

        Optional<Vehiculo> buscarPlaca = this.vehiculoService.listarPorPlaca("ABC - 789");
        if (buscarPlaca.isPresent()) {
            System.out.println("Placa encontrada: " + buscarPlaca.get());
        } else {
            System.out.println("Placa no encontrada.");
        }

        Optional<Vehiculo> buscarPedidoNumeroN = this.vehiculoService.listarPorPrecio(8000.00);
        if (buscarPedidoNumeroN.isPresent()) {
            System.out.println("Precio encontrado: " + buscarPedidoNumeroN.get());
        } else {
            System.out.println("Precio no encontrado.");
        }
    */
        return 0;
    }

}
