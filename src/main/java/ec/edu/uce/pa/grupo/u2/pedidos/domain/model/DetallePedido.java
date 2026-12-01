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
    @NamedQuery (name="DetallePedido.buscarPorLote", query="SELECT pd FROM DetallePedido pd WHERE pd.lote = :lote"),
    @NamedQuery (name="DetallePedido.bsucarPorCiudad", query="SELECT pd FROM DetallePedido pd WHERE pd.ciudad= :ciudad")
})

@NamedNativeQueries ({
    @NamedNativeQuery (name="DetallePedido.buscarPorLoteNamedNative", query="SELECT * FROM detalle_pedidos p WHERE p.dtll_lote = :lote", resultClass = DetallePedido.class),
    @NamedNativeQuery (name="DetallePedido.buscarPorCiudadNamedNative", query="SELECT * FROM detalle_pedidos p WHERE p.dtll_ciudad = :ciudad", resultClass = DetallePedido.class)
})
@Entity 
@Table (name = "detalle_pedidos")
public class DetallePedido {

    @Id //Primary key para el id
    @SequenceGenerator (name="detalle_pedido_seq", sequenceName = "detalle_pedido_seq_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "detalle_pedido_seq") //generar el id de manera automatica
    @Column (name = "dtll_id")//nombre de la columna de la bdd
    private Integer id;

    @Column (name ="dtll_cantidad")
    private Integer cantidad;

    @Column (name = "dtll_precio_unitario")
    private Double precioUnitario;

    @Column (name = "dtll_pais")
    private String pais;

    @Column (name = "dtll_ciudad")
    private String ciudad;

    @Column (name = "dtll_lote")
    private String lote;

    public DetallePedido(){
        
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Integer getCantidad() {
        return cantidad;
    }
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
    public Double getPrecioUnitario() {
        return precioUnitario;
    }
    public void setPrecioUnitario(Double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

     public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    @Override
    public String toString() {
        return "DetallePedido [id=" + id + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario + ", pais="
                + pais + ", ciudad=" + ciudad + ", lote=" + lote + "]";
    }

    



}
