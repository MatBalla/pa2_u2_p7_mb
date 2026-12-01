package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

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

@NamedQueries ({
    @NamedQuery (name="Producto.buscarPorCaja", query="SELECT p FROM Producto p WHERE p.caja = :caja"),
    @NamedQuery (name="Producto.buscarPorNombre", query="SELECT p FROM Producto p WHERE p.nombre = :nombre")
})
@NamedNativeQueries ({
    @NamedNativeQuery (name="Producto.buscarPorCajaNamedNative", query="SELECT * FROM productos p WHERE p.prod_caja = :caja", resultClass = Producto.class),
    @NamedNativeQuery (name="Producto.buscarPorNombreNamedNative", query="SELECT * FROM productos p WHERE p.prod_nombre = :nombre", resultClass = Producto.class)
})
@Entity 
@Table (name = "productos")
public class Producto {
    
    @Id //Primary key para el id
    @SequenceGenerator (name="producto_seq", sequenceName = "producto_seq_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "producto_seq") //generar el id de manera automatica
    @Column (name = "prod_id")//nombre de la columna de la bdd
    private Integer id;

    @Column (name ="prod_nombre")
    private String nombre;

    @Column (name = "prod_descripcion")
    private String descripcion;

    @Column (name = "prod_precio")
    private Double precio;

    @Column (name = "prod_cantidad")
    private Integer cantidad;

    @Column (name = "prod_caja")
    private String caja;


    public Producto(){

    }

    

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public Double getPrecio() {
        return precio;
    }
    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    public Integer getCantidad() {
        return cantidad;
    }
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getCaja() {
        return caja;
    }



    public void setCaja(String caja) {
        this.caja = caja;
    }



    @Override
    public String toString() {
        return "Producto [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", precio=" + precio
                + ", cantidad=" + cantidad + ", caja=" + caja + "]";
    }

    

    

}
