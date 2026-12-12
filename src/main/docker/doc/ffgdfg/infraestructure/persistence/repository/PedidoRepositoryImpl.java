package ec.edu.uce.pa.est.e2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.est.e2.pedido.domain.model.Pedido;
import ec.edu.uce.pa.est.e2.pedido.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    //******************* CRUD - JPA ***************
    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    @Override
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    //******************* READ - JPQL ***************
    @Override
    public Optional<Pedido> readNumber(String numPedido) {
        TypedQuery<Pedido> query = this.entityManager
                .createQuery("SELECT p FROM Pedido p WHERE p.numPedido = :numPedido", Pedido.class);
        query.setParameter("numPedido", numPedido);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    //******************* READ - NATIVE ***************
    @Override
    public Optional<Pedido> readNumberN(String numPedido) {
        TypedQuery<Pedido> query = this.entityManager
                .createNativeQuery("SELECT * FROM pedidos p WHERE p.pedd_numPedido = :numPedido", Pedido.class);
        query.setParameter("numPedido", numPedido);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    //******************* COUNT ALL - JPQL ***************
    @Override
    public Long countAll() {
        TypedQuery<Long> query = this.entityManager.createQuery("SELECT COUNT(p) FROM Pedido p", Long.class);
        return query.getSingleResult();
    }

    //******************* LIST ALL - NAMEDNATIVE ***************
    @Override
    public List<Pedido> lisAll() {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.listarTodo", Pedido.class);
        return query.getResultList();
    }

    //******************* LIST PRECIO - NAMED***************
    @Override
    public List<Pedido> listPrecio(Double precio) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.listarPorPrecio", Pedido.class);
        query.setParameter("precio", precio);
        return query.getResultList();
    }

    //******************* READ FOR ALGO - NATIVE***************
    @Override
    public Optional<Pedido> readCharacter(String caracter) {
        TypedQuery<Pedido> query = this.entityManager
                .createNativeQuery("SELECT * FROM pedidos p WHERE p.pedd_producto ILIKE (:caracter) ", Pedido.class);
        query.setParameter("caracter", "___");
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    //******************** LIST ALL PRECIO >= VALOR - CRITERIA**************
    /*
    equal: precio exactamente igual.
    greaterThan: precio mayor.
    greaterThanOrEqualTo: precio mayor o igual.
    */
    @Override
    public List<Pedido> listAllCondition(Double precio) {

        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> criteria = builder.createQuery(Pedido.class);
        Root<Pedido> pedidRoot = criteria.from(Pedido.class);

        criteria.select(pedidRoot).where(builder.greaterThanOrEqualTo(pedidRoot.<Double>get("precio"), precio));

        TypedQuery<Pedido> query = this.entityManager.createQuery(criteria);

        return query.getResultList();
    }

}
