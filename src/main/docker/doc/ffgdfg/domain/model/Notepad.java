package ec.edu.uce.pa.est.e2.pedido.domain.model;

public class Notepad {
    /*
    
    # String de coneccion a la base de datos
    quarkus.datasource.jdbc.url = jdbc:postgresql://localhost:5432/pa2_u2_e2
    # Tipo de base de datos
    quarkus.datasource.db-kind = postgresql
    # Usuario de la base de datos
    quarkus.datasource.username = postgres
    # Contraseña de la base de datos
    quarkus.datasource.password = labcom,2015
    # Mostrar las sentencias SQL en la consola
    quarkus.hibernate-orm.log.sql = true
    # Gestion de la base de datos - con update sincroniza lo que cambio
    quarkus.hibernate-orm.database.generation = update
    #quarkus.hibernate-orm.schema-management.strategy = update
    
    
    @Id 
    @Column (name = "pedd_id")
    @SequenceGenerator(name = "pedd_seq", sequenceName = "pedd_seq_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "pedd_seq")
    private Integer id;
    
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
    
    //******************* READ - NATIVE **************
    
    .createNativeQuery("SELECT * FROM pedidos p WHERE p.pedd_numPedido = :numPedido", Pedido.class);
    query.setParameter("numPedido", numPedido);
    
    //******************* READ - NAMED **************
    // Esta anotacion se coloca sobre la clase - Entity.
    @NamedQuery(name = "Pedido.buscarPorNumero", query = "SELECT p FROM Pedido p WHERE p.numPedido = :numPedido")
    
    .createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
    query.setParameter("numPedido", numPedido);
    
    //******************* READ - NAMED NATIVE QUERY *******************
    // Esta anotacion se coloca sobre la clase Entity.
    @NamedNativeQuery(name = "Pedido.buscarPorNumeroNamedNative", query = "SELECT * FROM pedidos p WHERE p.pedd_numPedido = :numPedido", resultClass = Pedido.class)
    
    .createNamedQuery("Pedido.buscarPorNumeroNamedNative", Pedido.class);
    query.setParameter("numPedido", numPedido);
    
    //******************* READ - CRITERIA API *******************
    @Override
    public Optional<Pedido> readNumberCriteria(String numPedido) {
    CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
    CriteriaQuery<Pedido> criteria = builder.createQuery(Pedido.class);
    Root<Pedido> pedidoRoot = criteria.from(Pedido.class);
    
    criteria.select(pedidoRoot)
            .where(builder.equal(pedidoRoot.get("numPedido"), numPedido));
    
    TypedQuery<Pedido> query = this.entityManager.createQuery(criteria);
    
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
    
    DROP SCHEMA public CASCADE;
    CREATE SCHEMA public
    
    SELECT * FROM public.pedidos p WHERE LOWER (p.pedd_producto) LIKE LOWER ('%q%')
    SELECT * FROM public.pedidos p WHERE (p.pedd_producto) ILIKE ('_____')
    SELECT * FROM public.pedidos p WHERE (p.pedd_producto) ILIKE ('%n')
    
    
    */

}
