package ec.edu.uce.pa.est.e2.pedido;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.est.e2.pedido.application.PedidoService;
import ec.edu.uce.pa.est.e2.pedido.domain.model.Pedido;
import ec.edu.uce.pa.est.e2.pedido.infraestructure.extension.DescuentoPlus;
import ec.edu.uce.pa.est.e2.pedido.infraestructure.extension.DescuentoVIP;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;


public class Main implements QuarkusApplication {

    @Override
    public int run(String... args) throws Exception {
        System.out.println("\nInicio de estudio....\n");

        /* 
        Pedido pedido = new Pedido();
        
        pedido.setProducto("CANELA");
        pedido.setNumPedido("NUM 004");
        pedido.setPrecio(1000.00);
        pedido.setFecha(LocalDateTime.now());
          
        this.pedidoService.guardar(pedido, descuentoVIP);
        */

        /* 
        Optional<Pedido> buscarPedido = this.pedidoService.buscarPorId(3);
        if (buscarPedido.isPresent()) {
            System.out.println("Pedido encontrado: " + buscarPedido.get() + "\n");
        } else {
            System.out.println("Pedido no encontrado.\n");
        }
         */

        /* 
        Optional<Pedido> pedido1 = this.pedidoService.buscarPorId(1);
        if (pedido1.isPresent()) {
            Pedido pedidoActualizado = pedido1.get();
            pedidoActualizado.setPrecio(1.50);
            this.pedidoService.actualizar(pedidoActualizado);
        } else {
            System.out.println("Pedido no encontrado.\n");
        }
        */

        /* 
        this.pedidoService.eliminar(3);
        */

        /*
        Optional<Pedido> buscarPedidoNumero = this.pedidoService.buscarPorNumero("NUM 001");
        if (buscarPedidoNumero.isPresent()) {
            System.out.println("Pedido encontrado: " + buscarPedidoNumero.get());
        } else {
            System.out.println("Pedido no encontrado.");
        } 
        */

        /* 
        Optional<Pedido> buscarPedidoNumeroN = this.pedidoService.buscarPorNumeroN("NUM 002");
        if (buscarPedidoNumeroN.isPresent()) {
            System.out.println("Pedido encontrado: " + buscarPedidoNumeroN.get());
        } else {
            System.out.println("Pedido no encontrado.");
        }
        */

        /* 
        Long contar = this.pedidoService.contarTodo();
        System.out.println(contar);
        */

       /* 
        List<Pedido> mostarTodo = this.pedidoService.listarTodo();
        mostarTodo.forEach(System.out::println);
        */

        /* 
        List<Pedido> listarPorPrecio = this.pedidoService.listarPorPrecio(2.00);
        listarPorPrecio.forEach(System.out::println);
        */

        /* 
        Optional<Pedido> buscarPorCaracter = this.pedidoService.buscarPorCaracter("");
         if (buscarPorCaracter.isPresent()) {
            System.out.println("Pedido encontrado: " + buscarPorCaracter.get());
        } else {
            System.out.println("Pedido no encontrado.");
        } 
         */

	/* 
        List<Pedido> listarPorPrecio = this.pedidoService.listarPedidoMayorIgual(1.50);
        listarPorPrecio.forEach(System.out::println);
	*/

        return 0;
    }

}
