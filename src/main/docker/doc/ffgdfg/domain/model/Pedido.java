package ec.edu.uce.pa.est.e2.pedido.domain.model;

import java.time.LocalDateTime;

import jakarta.inject.Named;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedNativeQueries ({
    @NamedNativeQuery (name = "Pedido.listarTodo", query = "SELECT * FROM pedidos p", resultClass = Pedido.class)
})

@NamedQueries ({
    @NamedQuery (name = "Pedido.listarPorPrecio", query = "SELECT p FROM Pedido p WHERE p.precio >= :precio")
})
@Table (name = "pedidos")
@Entity 
public class Pedido {

    @Id 
    @Column (name = "pedd_id")
    @SequenceGenerator(name = "pedd_seq", sequenceName = "pedd_seq_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "pedd_seq")
    private Integer id;

    @Column (name = "pedd_producto")
    private String producto;

    @Column (name = "pedd_precio")
    private Double precio;

    @Column (name = "pedd_fecha")
    private LocalDateTime fecha;

    @Column (name = "pedd_numPedido")
    private String numPedido;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(String numPedido) {
        this.numPedido = numPedido;
    }

    @Override
    public String toString() {
        return "Pedido [id = " + id + ", producto = " + producto + ", precio = " + precio + ", fecha = " + fecha
                + ", numPedido = " + numPedido + "]";
    }

}
