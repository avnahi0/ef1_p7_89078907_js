package eva.p7.js.concesionaria.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import eva.p7.js.concesionaria.domain.model.Vehiculo;
import eva.p7.js.concesionaria.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Optional<Vehiculo> read(Integer id) {
        Vehiculo vehiculo = this.entityManager.find(Vehiculo.class, id);
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void delete(Integer id) {
        Optional<Vehiculo> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

    // ******************* LEER POR PLACA - JPQL ***************
    @Override
    public Optional<Vehiculo> readPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager
                .createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa", Vehiculo.class);
        query.setParameter("placa", placa);
        Vehiculo vehiculo = null;
        if (!query.getResultList().isEmpty()) {
            vehiculo = query.getResultList().get(0);
        }
        return Optional.ofNullable(vehiculo);
    }

    // ******************* LEER PRECIO - NATIVE ***************
    @Override
    public Optional<Vehiculo> readPrecio(Double precio) {
        TypedQuery<Vehiculo> query = this.entityManager
                .createNativeQuery("SELECT * FROM pedidos v WHERE v.vehi_precio = :vehi_precio", Vehiculo.class);
        query.setParameter("precio", precio);
        Vehiculo vehiculo = null;
        if (!query.getResultList().isEmpty()) {
            vehiculo = query.getResultList().get(0);
        }
        return Optional.ofNullable(vehiculo);
    }

    // ******************** LISTAR POR MARCA - CRITERIA**************
    @Override
    public List<Vehiculo> listMarca(String marca) {

        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteria = builder.createQuery(Vehiculo.class);
        Root<Vehiculo> vehiculoRoot = criteria.from(Vehiculo.class);

        criteria.select(vehiculoRoot).where(builder.equal(vehiculoRoot.get("marca"), marca));

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(criteria);

        return query.getResultList();
    }

    // ******************** LISTAR POR MODELO - CRITERIA**************
    @Override
    public List<Vehiculo> listModelo(String modelo) {

        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteria = builder.createQuery(Vehiculo.class);
        Root<Vehiculo> vehiculoRoot = criteria.from(Vehiculo.class);

        criteria.select(vehiculoRoot).where(builder.equal(vehiculoRoot.get("modelo"), modelo));

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(criteria);

        return query.getResultList();
    }

// ******************** LISTAR POR AÑO DE FABRICACION - CRITERIA**************
    @Override
    public List<Vehiculo> listAñoFabricacion(String añoFabricacion) {

        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteria = builder.createQuery(Vehiculo.class);
        Root<Vehiculo> vehiculoRoot = criteria.from(Vehiculo.class);

        criteria.select(vehiculoRoot).where(builder.equal(vehiculoRoot.get("añoFabricacion"), añoFabricacion));

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(criteria);

        return query.getResultList();
    }

    // ******************** LISTAR POR PRECIO >= - CRITERIA**************
    @Override
    public List<Vehiculo> listPrecio(Double precio) {

        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> criteria = builder.createQuery(Vehiculo.class);
        Root<Vehiculo> vehiculoRoot = criteria.from(Vehiculo.class);

        criteria.select(vehiculoRoot).where(builder.lessThanOrEqualTo(vehiculoRoot.get("vehi_precio"), precio));

        TypedQuery<Vehiculo> query = this.entityManager.createQuery(criteria);

        return query.getResultList();
    }
}
