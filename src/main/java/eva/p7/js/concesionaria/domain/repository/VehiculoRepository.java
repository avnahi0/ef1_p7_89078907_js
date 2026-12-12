package eva.p7.js.concesionaria.domain.repository;

import java.util.List;
import java.util.Optional;

import eva.p7.js.concesionaria.domain.model.Vehiculo;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public interface VehiculoRepository {

    // CREATE
    public void create(Vehiculo vehiculo);

    // READ ID
    public Optional<Vehiculo> read(Integer id);

    // UPDATE
    public void update(Vehiculo vehiculo);

    // DELETE
    public void delete(Integer id);

    // ******************* LEER POR PLACA - JPQL ***************
    Optional<Vehiculo> readPlaca(String numPedido);

    // ******************* LEER PRECIO - NATIVE ***************
    Optional<Vehiculo> readPrecio(Double precio);

    //******************** LISTAR POR MARCA - CRITERIA**************
    List<Vehiculo> listMarca(String marca);

    //******************** LISTAR POR MODELO - CRITERIA**************
    List<Vehiculo> listModelo(String modelo);

    // ******************** LISTAR POR AÑO DE FABRICACION - CRITERIA**************
    List<Vehiculo> listAñoFabricacion(String añoFabricacion);

     // ******************** LISTAR POR PRECIO >= - CRITERIA**************
    List<Vehiculo> listPrecio(Double precio);

}
