package ec.edu.uce.pa.est.e2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.est.e2.pedido.domain.model.Pedido;

public interface PedidoRepository {

    //******************* CRUD - JPA ***************

    //CREATE
    public void create(Pedido pedido);

    //READ ID
    public Optional<Pedido> read(Integer id);

    //UPDATE
    public void update(Pedido pedido);

    //DELETE
    public void delete(Integer id);

    //******************* READ - JPQL ***************
    public Optional<Pedido> readNumber(String number);

    //******************* READ - NATIVE ***************
    public Optional<Pedido> readNumberN(String number);

    //******************* COUNT ALL - JPQL ***************
    public Long countAll();

    //******************* LIST ALL - NAMEDNATIVE ***************
    public List<Pedido> lisAll();

    //******************* LIST PRECIO - NAMED***************
    public List<Pedido> listPrecio(Double precio);

    //******************* READ FOR ALGO - NATIVE***************
    public Optional<Pedido> readCharacter(String caracter);

    //******************** LIST ALL PRECIO >= VALOR - CRITERIA**************
    public List<Pedido> listAllCondition(Double precio);
}
