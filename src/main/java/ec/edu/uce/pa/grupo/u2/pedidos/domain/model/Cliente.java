package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;



@NamedQueries ({
    @NamedQuery (name="Cliente.buscarPorCedula", query = "SELECT c FROM Cliente c WHERE c.cedula = :cedula"),
    @NamedQuery (name="Cliente.buscarPorCorreo", query = "SELECT c FROM Cliente c WHERE c.correo = :correo")
})

//Usa la tabla y columnas
@NamedNativeQueries ({
    @NamedNativeQuery (name="Cliente.buscarPorCedulaNamedNative", query="SELECT * FROM clientes c WHERE c.cli_cedula = :cedula ", resultClass = Cliente.class),
    @NamedNativeQuery (name="Cliente.buscarPorCorreoNamedNative", query="SELECT * FROM clientes c WHERE c.cli_correo = :correo", resultClass = Cliente.class)
})
@Entity 
@Table (name = "clientes")
public class Cliente {

    @Id //Primary key para el id
    @SequenceGenerator (name="cliente_seq", sequenceName = "cliente_seq_db", allocationSize = 1)
    @GeneratedValue (strategy = GenerationType.SEQUENCE, generator = "cliente_seq") //generar el id de manera automatica
    @Column (name = "cli_id")//nombre de la columna de la bdd
    private Integer id;

    @Column (name ="cli_nombre")
    private String nombre;

    @Column (name = "cli_correo")
    private String correo;

    @Column (name = "cli_telefono")
    private String telefono;

    @Column (name = "cli_direccion")
    private String direccion;

    @Column (name = "cli_cedula")
    private String cedula;



    public Cliente (){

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
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    @Override
    public String toString() {
        return "Cliente [id=" + id + ", nombre=" + nombre + ", correo=" + correo + ", telefono=" + telefono
                + ", direccion=" + direccion + ", cedula=" + cedula + "]";
    }

}
