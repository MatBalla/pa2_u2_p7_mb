package ec.edu.uce.pa.grupo.u2.pedidos.infrastructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@ApplicationScoped 
public class ProductoRepositoryImpl implements ProductoRepository{
    
@Inject 
    private EntityManager entityManager; // Inyección de la instancia de EntityManager para interactuar con la base de datos

    //Create
    public void create(Producto producto) {
        // Implementación de la lógica para crear un pedido en la base de datos
        this.entityManager.persist(producto); // persist = insertar un registro en la base de datos

    }

    //Read por id
    public Producto read(Integer id) {
        // Implementación de la lógica para leer un pedido por su ID desde la base de datos
        
        return this.entityManager.find(Producto.class, id); // find = buscar un registro en la base de datos por su ID
    }

    //Update
    public void update(Producto producto) {
        // Implementación de la lógica para actualizar un pedido en la base de datos

        this.entityManager.merge(producto); // merge = actualizar un registro en la base de datos 

    }

    //Delete
    public void delete(Integer id) {
        // Implementación de la lógica para eliminar un pedido por su ID desde la base de datos
        
        Producto producto = this.read(id); //se llama al metodom read para obtener el pedido a eliminar
        this.entityManager.remove(producto); // remove = eliminar un registro en la base de datos por su ID

    }
    //JPQL

    @Override
    public Optional<Producto> readByBox(String caja) {
        TypedQuery<Producto> query = this.entityManager.createQuery("SELECT pr FROM Producto pr WHERE pr.caja = :cajaVariable", Producto.class);
        query.setParameter("cajaVariable", caja);
        return Optional.ofNullable(query.getSingleResult());
    }

    @Override
    public List<Producto> readAllBox() {
        TypedQuery<Producto> query = this.entityManager.createQuery("SELECT pr FROM Producto pr", Producto.class);
        return query.getResultList();
    }

    //Native
    @Override
    public Optional<Producto> readByBoxNative(String caja) {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM productos p WHERE p.prod_caja = :cajaVariable", Producto.class);
        query.setParameter("cajaVariable", caja);
        return Optional.ofNullable((Producto)query.getSingleResult());
    }

    @Override
    public List<Producto> readAllBoxNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM productos", Producto.class);
        return query.getResultList();
    }

    //Named
    //@NamedQuery (name="Producto.buscarPorCaja", query="SELECT p FROM Producto p WHERE p.caja = :caja"),
    @Override
    public Optional<Producto> readByBoxNamed(String caja) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorCaja", Producto.class);
        query.setParameter("caja", caja);
        Producto producto = null;
        if(!query.getResultList().isEmpty()){
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    //@NamedQuery (name="Producto.buscarPorNombre", query="SELECT p FROM Producto P WHERE p.nombre = :nombre")
    @Override
    public Optional<Producto> readByNameNamed(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        query.setParameter("nombre", nombre);
        Producto producto = null;
        if(!query.getResultList().isEmpty()){
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    //NamedNative
    //@NamedNativeQuery (name="Producto.buscarPorCajaNamedNative", query="SELECT * FROM productos p WHERE p.prod_caja = :caja", resultClass = Producto.class),
    
    @Override
    public Optional<Producto> readByBoxNamedNative(String caja) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorCajaNamedNative", Producto.class);
        query.setParameter("caja", caja);
        Producto producto = null;
        if(!query.getResultList().isEmpty()){
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    //@NamedNativeQuery (name="Producto.buscarPorNombreNamedNative", query="SELECT * FROM productos p WHERE p.prod_nombre = :nombre", resultClass = Producto.class)

    @Override
    public Optional<Producto> readByNameNamedNative(String nombre) {
        TypedQuery<Producto> query = this.entityManager.createNamedQuery("Producto.buscarPorNombreNamedNative",Producto.class);
        query.setParameter("nombre", nombre);
        Producto producto = null;
        if(!query.getResultList().isEmpty()){
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readyByBoxCriteria(String caja) {
        //RECORDAR -> CCRPT
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Producto> quweCriteriaQuery = builder.createQuery(Producto.class);
        Root<Producto> entidad = quweCriteriaQuery.from(Producto.class);
        //Si no recuerdas el nombre -> Predi(C)ate: c de condicion
        Predicate condicion = builder.equal(entidad.get("caja"), caja);
        
        quweCriteriaQuery.select(entidad).where(condicion);

        TypedQuery<Producto> query = this.entityManager.createQuery(quweCriteriaQuery);
        Producto producto = null;
        if(!query.getResultList().isEmpty()){
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public List<Producto> readyAllDinamic(String nombre, String caja, Double precio) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Producto> queryCriteria = builder.createQuery(Producto.class);
        Root<Producto> entidad = queryCriteria.from(Producto.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(nombre!= null){
            Predicate condicionNombre = builder.equal(entidad.get("nombre"), nombre);
            condiciones.add(condicionNombre);
        }

        if(caja!= null){
            Predicate condicionCaja = builder.equal(entidad.get("caja"), caja);
            condiciones.add(condicionCaja);
        }

        if(precio!=null){
            Predicate condicionPrecio = builder.equal(entidad.get("precio"), precio);
            condiciones.add(condicionPrecio);
        }
        queryCriteria.select(entidad).where(condiciones);

        TypedQuery<Producto> query = this.entityManager.createQuery(queryCriteria);
        return query.getResultList();
    }

}
