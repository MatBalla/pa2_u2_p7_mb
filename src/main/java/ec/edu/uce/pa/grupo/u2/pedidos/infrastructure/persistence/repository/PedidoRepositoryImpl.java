package ec.edu.uce.pa.grupo.u2.pedidos.infrastructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

//Se prgorama el CRUD, a travez de una interfaz
@ApplicationScoped 
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject 
    private EntityManager entityManager; // Inyección de la instancia de EntityManager para interactuar con la base de datos

    //Create
    public void create(Pedido pedido) {
        // Implementación de la lógica para crear un pedido en la base de datos
        this.entityManager.persist(pedido); // persist = insertar un registro en la base de datos

    }

    //Read por id
    public Optional<Pedido> read(Integer id) {
        // Implementación de la lógica para leer un pedido por su ID desde la base de datos
        Pedido pedido = this.entityManager.find(Pedido.class, id); 
        return  Optional.ofNullable(pedido);// find = buscar un registro en la base de datos por su ID
    }

    //Update
    public void update(Pedido pedido) {
        // Implementación de la lógica para actualizar un pedido en la base de datos

        this.entityManager.merge(pedido); // merge = actualizar un registro en la base de datos 

    }

    //Delete
    public void delete(Integer id) {
        // Implementación de la lógica para eliminar un pedido por su ID desde la base de datos
        
        Optional<Pedido> pedido = this.read(id); //se llama al metodom read para obtener el pedido a eliminar
        pedido.ifPresent(this.entityManager::remove);// remove = eliminar un registro en la base de datos por su ID

    }

    //JPQL

     @Override
    public Optional<Pedido> readByNumber(String numero) {
        //Consulta jpql
        //createQuery(Consulta, Objeto)
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p WHERE p.numero = :numeroVariable", Pedido.class);
        //setParameter(nombre_variable, valorVariable);
        //permite reeemplazar en mi jpql una variable que he declarado por una variable que he declarado en el método
        query.setParameter("numeroVariable", numero);
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);

        //devuelve todo
        return query.getResultList();
    }

    //Native
    @Override
    public Optional<Pedido> readNativeNumber(String numero) {
        //Query se usa porque no se sabe con que se va a trabajkar
        Query mQuery = this.entityManager.createNativeQuery("SELECT * FROM Pedidos p WHERE p.pedd_numero = :numeroVariable", Pedido.class);
        mQuery.setParameter("numeroVariable", numero);
        return Optional.ofNullable((Pedido)mQuery.getSingleResult());
    }

    @Override
    public List<Pedido> readNativeAll() {
        Query Mquery = this.entityManager.createNativeQuery("SELECT * FROM Pedidos", Pedido.class);

        //devuelve todo
        return Mquery.getResultList();
    }

    //Named
    @Override
    public Optional<Pedido> readNativeNumberNamed(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if(!miQuery.getResultList().isEmpty()){
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    
    }

    @Override
    public Optional<Pedido> readByProductNamed(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if(!miQuery.getResultList().isEmpty()){
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    //NamedNative
    @Override
    public Optional<Pedido> readNativeNumberNamedNative(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative", Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if(!miQuery.getResultList().isEmpty()){
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
        
    }

    @Override
    public Optional<Pedido> readNativeProductNamedNative(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative", Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if(!miQuery.getResultList().isEmpty()){
            pedido = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);


    }

    //Criteria Api Query o Criteria Query
    @Override
    public Optional<Pedido> readNativeNumberCriteria(String numeroParametro) {
        //1. Crear la clase que va a construir la consulta
        CriteriaBuilder mBuilder = this.entityManager.getCriteriaBuilder();
        //2. Definir que me va a responder la consulta
        CriteriaQuery<Pedido> miQuery = mBuilder.createQuery(Pedido.class);
        //3. Deinir la tabla a la que vamos a consultar
        Root<Pedido> entidad= miQuery.from(Pedido.class);
        //4. Definir las condiciones de la consulta
        //Cada condición es un predicado que puede ser and() u or()
        Predicate condicion = mBuilder.equal(entidad.get("numero"), numeroParametro);
        //5. Definir el SELECT
        miQuery.select(entidad).where(condicion);

        //Lo mismo de las otras consultas
        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
        Pedido pedido = null;
        if(!query.getResultList().isEmpty()){
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);

    }

    @Override
    public List<Pedido> readNativeAllFiltros(String numero, String producto, Double precioMinimo) {
        //1. Crear la clase que va a construir la consulta
        CriteriaBuilder mBuilder = this.entityManager.getCriteriaBuilder();
        //2. Definir que me va a responder la consulta
        CriteriaQuery<Pedido> miQuery = mBuilder.createQuery(Pedido.class);
        //3. Deinir la tabla a la que vamos a consultar
        Root<Pedido> entidad= miQuery.from(Pedido.class);

        //Definir lista de predicados
        List<Predicate> condiciones = new ArrayList<>();
        
        //numero = numero
        if(numero!= null){
            Predicate condicionNumero = mBuilder.equal(entidad.get("numero"), numero);
            condiciones.add(condicionNumero);
        }

        //producto like %producto%
        if(producto!= null){
        Predicate condicionProducto = mBuilder.like(entidad.get("producto"),"%" +  producto+ "%");
        condiciones.add(condicionProducto);
        }

        //precio>= precioMinimo
        if(precioMinimo!= null){
        Predicate condicionPrecio = mBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo);
        condiciones.add(condicionPrecio);
        }

        //5. Definir el SELECT
        miQuery.select(entidad).where(condiciones);//

        TypedQuery<Pedido> query = this.entityManager.createQuery(miQuery);
        
        return query.getResultList();




    }

    


}
