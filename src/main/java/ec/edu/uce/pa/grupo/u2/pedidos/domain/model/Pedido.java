package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import java.time.LocalDateTime;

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


//Convención: NamedQueries({Dentro cada query}) o cada query individual fuera
//NamedNativeQuery -> NativeQuery con NamedQuery
@NamedQueries ({
    @NamedQuery (name="Pedido.buscarPorNumero", query="SELECT p FROM Pedido p WHERE p.numero = :numero"),
    @NamedQuery (name="Pedido.buscarPorProducto", query="SELECT p FROM Pedido p WHERE p.producto = :producto")
})

//NamedNativeQuery
@NamedNativeQueries ({
    @NamedNativeQuery(name = "Pedido.buscarPorNumeroNamedNative", query = "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero", resultClass = Pedido.class),
    @NamedNativeQuery(name = "Pedido.buscarPorProductoNamedNative", query = "SELECT * FROM pedidos p WHERE p.pedd_producto = :producto",resultClass = Pedido.class)
})
@Entity //la enmtidad es administrada por Jakarta Persistence Api
@Table (name = "pedidos") //nombre de la tabla en la bdd
public class Pedido {

    @Id //Primary key para el id
    @SequenceGenerator (name="pedido_seq", sequenceName = "pedido_seq_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "pedido_seq") //generar el id de manera automatica
    @Column (name = "pedd_id")//nombre de la columna de la bdd
    private Integer id;

    @Column (name ="pedd_producto")
    private String producto;

    @Column (name = "pedd_precio")
    private Double precio;

    @Column (name = "pedd_fecha")
    private LocalDateTime fecha;

    @Column (name = "pedd_numero")
    private String numero;

    public Pedido(){
        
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
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

     public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", producto=" + producto + ", precio=" + precio + ", fecha=" + fecha + ", numero="
                + numero + "]";
    }

    

}
