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
    @NamedQuery (name="Pago.buscarPorTurno", query="SELECT p FROM Pago p WHERE p.turno = :turno"),
    @NamedQuery (name="Pago.buscarPorEstado", query="SELECT p FROM Pago p WHERE p.estado = :estado")
})

@NamedNativeQueries ({
    @NamedNativeQuery (name="Pago.buscarPorTurnoNamedNative", query="SELECT * FROM pagos p WHERE p.pago_turno = :turno", resultClass = Pago.class),
    @NamedNativeQuery (name="Pago.buscarPorEstadoNamedNative", query="SELECT * FROM pagos p WHERE p.pago_estado = :estado", resultClass = Pago.class)
})
@Entity 
@Table (name = "pagos")
public class Pago {

    @Id //Primary key para el id
    @SequenceGenerator (name="pago_seq", sequenceName = "pago_seq_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "pago_seq") //generar el id de manera automatica
    @Column (name = "pago_id")//nombre de la columna de la bdd
    private Integer id;

    @Column (name ="pago_metodo_pago")
    private String metodoPago;

    @Column (name = "pago_monto")
    private Double monto;

    @Column (name = "pago_estado")
    private String estado;

    @Column (name = "pago_fecha_pago")
    private String fechaPago;

    @Column (name = "pago_turno")
    private String turno;

    public Pago(){
        
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getMetodoPago() {
        return metodoPago;
    }
    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    public Double getMonto() {
        return monto;
    }
    public void setMonto(Double monto) {
        this.monto = monto;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }
    
    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return "Pago [id=" + id + ", metodoPago=" + metodoPago + ", monto=" + monto + ", estado=" + estado
                + ", fechaPago=" + fechaPago + ", turno=" + turno + "]";
    }



}
