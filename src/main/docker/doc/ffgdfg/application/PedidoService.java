package ec.edu.uce.pa.est.e2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.est.e2.pedido.domain.model.Pedido;
import ec.edu.uce.pa.est.e2.pedido.domain.repository.PedidoRepository;
import ec.edu.uce.pa.est.e2.pedido.infraestructure.extension.Descuento;
import ec.edu.uce.pa.est.e2.pedido.infraestructure.interceptor.MedirTiempo;
import ec.edu.uce.pa.est.e2.pedido.infraestructure.interceptor.Notificacion;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    @MedirTiempo
    public void guardar(Pedido pedido, Descuento descuento) {

        Double precioFinal = descuento.calcularDescuento(pedido.getPrecio());
        pedido.setPrecio(precioFinal);

        this.pedidoRepository.create(pedido);
    }

    @Notificacion
    public Optional<Pedido> buscarPorId(Integer id) {
        return this.pedidoRepository.read(id);
    }

    @MedirTiempo
    public void actualizar(Pedido pedido) {
        this.pedidoRepository.update(pedido);
    }

    @MedirTiempo
    public void eliminar(Integer id) {
        this.pedidoRepository.delete(id);
    }

    //******************* READ - JPQL ***************
    public Optional<Pedido> buscarPorNumero(String numbre) {
        return this.pedidoRepository.readNumber(numbre);
    }

    //******************* READ - NATIVE ***************
    public Optional<Pedido> buscarPorNumeroN(String numero) {
        return this.pedidoRepository.readNumberN(numero);
    }

    //******************* COUNT ALL - JPQL ***************
    public Long contarTodo() {
        return this.pedidoRepository.countAll();
    }

    //******************* LIST ALL - NAMEDNATIVE ***************
    public List<Pedido> listarTodo() {
        return this.pedidoRepository.lisAll();
    }

    //******************* LIST PRECIO - NAMED***************
    public List<Pedido> listarPorPrecio(Double precio) {
        return this.pedidoRepository.listPrecio(precio);
    }

    //******************* READ FOR ALGO - NATIVE***************
    public Optional<Pedido> buscarPorCaracter(String caracter){
        return this.pedidoRepository.readCharacter(caracter);
    }

    //******************** LIST ALL PRECIO >= VALOR - CRITERIA**************
    public List<Pedido> listarPedidoMayorIgual(Double precio){
        return this.pedidoRepository.listAllCondition(precio);
    }

}
