package ec.edu.uce.pa.grupo.u2.pedidos.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;


import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped 
public class ClienteRepositoryImpl implements ClienteRepository{

    @Inject 
    private EntityManager entityManager; // Inyección de la instancia de EntityManager para interactuar con la base de datos

    //Create
    public void create(Cliente cliente) {
        // Implementación de la lógica para crear un pedido en la base de datos
        this.entityManager.persist(cliente); // persist = insertar un registro en la base de datos

    }

    //Read por id
    public Cliente read(Integer id) {
        // Implementación de la lógica para leer un pedido por su ID desde la base de datos
        
        return this.entityManager.find(Cliente.class, id); // find = buscar un registro en la base de datos por su ID
    }

    //Update
    public void update(Cliente cliente) {
        // Implementación de la lógica para actualizar un pedido en la base de datos

        this.entityManager.merge(cliente); // merge = actualizar un registro en la base de datos 

    }

    //Delete
    public void delete(Integer id) {
        // Implementación de la lógica para eliminar un pedido por su ID desde la base de datos
        
        Cliente cliente = this.read(id); //se llama al metodom read para obtener el pedido a eliminar
        this.entityManager.remove(cliente); // remove = eliminar un registro en la base de datos por su ID

    }

    //JPQL
    @Override
    public Optional<Cliente> readByIdentification(String cedula) {
        TypedQuery<Cliente> query = this.entityManager.createQuery("SELECT c FROM Cliente c WHERE c.cedula = :cedula", Cliente.class);
        query.setParameter("cedula", cedula);
        return Optional.ofNullable(query.getSingleResult());
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager.createQuery("SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }

    //Native
    @Override
    public Optional<Cliente> readyByIdentificationNative(String cedula) {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM Clientes c WHERE c.cli_cedula = :cedulaVariable", Cliente.class);
        query.setParameter("cedulaVariable", cedula);
        return Optional.ofNullable((Cliente)query.getSingleResult());
    }

    @Override
    public List<Cliente> readAllIdentificationsNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM Clientes", Cliente.class);
        return query.getResultList();
    }

    //Named
    //@NamedQuery (name="Cliente.buscarPorCedula", query = "SELECT * FROM Cliente c WHERE c.cedula = :cedula"),
    @Override
    public Optional<Cliente> readyByIdentificationNamed(String cedula) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorCedula", Cliente.class);
        query.setParameter("cedula", cedula);
        Cliente cliente = null;
        if(!query.getResultList().isEmpty()){
            cliente = query.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    //@NamedQuery (name="Cliente.buscarPorCorreo", query = "SELECT * FROM Cliente c WHERE c.correo = :correo")
    @Override
    public Optional<Cliente> readyByEmailNamed(String correo) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorCorreo", Cliente.class);
        query.setParameter("correo", correo);
        Cliente cliente = null;
        if(!query.getResultList().isEmpty()){
            cliente = query.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    //NamedNative
    //@NamedNativeQuery (name="Cliente.buscarPorCedulaNamedNative", query="SELECT c FROM clientes c WHERE c.cedula = :cedula ", resultClass = Cliente.class),
    
    @Override
    public Optional<Cliente> readyByIdentificationNamedNative(String cedula) {
            TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorCedulaNamedNative", Cliente.class);
            query.setParameter("cedula", cedula);
            Cliente cliente = null;
            if(!query.getResultList().isEmpty()){
                cliente = query.getResultList().get(0);
            }
            return Optional.ofNullable(cliente);
    }

    //@NamedNativeQuery (name="Cliente.buscarPorCorreoNamedNative", query="SELECT c FROM clientes c WHERE c.correo = :correo", resultClass = Cliente.class)

    @Override
    public Optional<Cliente> readyByEmailNamedNative(String correo) {
        TypedQuery<Cliente> query= this.entityManager.createNamedQuery("Cliente.buscarPorCorreoNamedNative", Cliente.class);
        query.setParameter("correo", correo);
        Cliente cliente = null;
            if(!query.getResultList().isEmpty()){
                cliente = query.getResultList().get(0);
            }
            return Optional.ofNullable(cliente);
    }

}
