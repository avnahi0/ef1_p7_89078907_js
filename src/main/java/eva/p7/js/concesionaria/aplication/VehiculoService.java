package eva.p7.js.concesionaria.aplication;

import java.util.List;
import java.util.Optional;

import eva.p7.js.concesionaria.domain.model.Vehiculo;
import eva.p7.js.concesionaria.domain.repository.VehiculoRepository;
import eva.p7.js.concesionaria.infraestructure.Interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    // CREATE
    @MedirTiempo
    public void guardar(Vehiculo vehiculo){
        this.vehiculoRepository.create(vehiculo);
    }

    // READ ID
    @MedirTiempo
    public Optional<Vehiculo> buscarPorId(Integer id){
        return this.vehiculoRepository.read(id);
    }

    // UPDATE
    @MedirTiempo
    public void actualizar(Vehiculo vehiculo){
        this.vehiculoRepository.update(vehiculo);
    }

    // DELETE
    @MedirTiempo
    public void eliminar(Integer id){
        this.vehiculoRepository.delete(id);
    }

    // ******************* LEER POR PLACA - JPQL ***************
    public Optional<Vehiculo> listarPorPlaca(String numPedido){
        return this.vehiculoRepository.readPlaca(numPedido);
    }

    // ******************* LEER PRECIO - NATIVE ***************
    public Optional<Vehiculo> listarPorPrecio(Double precio){
        return this.vehiculoRepository.readPrecio(precio);
    }

    //******************** LISTAR POR MARCA - CRITERIA**************
    public List<Vehiculo> listPorMarca(String marca){
        return this.vehiculoRepository.listMarca(marca);
    }

    //******************** LISTAR POR MODELO - CRITERIA**************
    public List<Vehiculo> listPorModelo(String modelo){
        return this.vehiculoRepository.listModelo(modelo);
    }

    // ******************** LISTAR POR AÑO DE FABRICACION - CRITERIA**************
    public List<Vehiculo> listarPorAñoFabricacion(String añoFabricacion){
        return this.vehiculoRepository.listAñoFabricacion(añoFabricacion);
    }

     // ******************** LISTAR POR PRECIO >= - CRITERIA**************
    public List<Vehiculo> listPorPrecio(Double precio){
        return this.vehiculoRepository.listPrecio(precio);
    }
}
