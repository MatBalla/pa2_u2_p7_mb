package ec.edu.uce.pa.grupo.u2.pedidos.infrastructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.DetallePedidoRepository;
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
public class DetallePedidoRepositoryImpl implements  DetallePedidoRepository{

   @Inject 
    private EntityManager entityManager; // Inyección de la instancia de EntityManager para interactuar con la base de datos

    //Create
    public void create(DetallePedido detallePedido) {
        // Implementación de la lógica para crear un pedido en la base de datos
        this.entityManager.persist(detallePedido); // persist = insertar un registro en la base de datos

    }

    //Read por id
    public DetallePedido read(Integer id) {
        // Implementación de la lógica para leer un pedido por su ID desde la base de datos
        
        return this.entityManager.find(DetallePedido.class, id); // find = buscar un registro en la base de datos por su ID
    }

    //Update
    public void update(DetallePedido detallePedido) {
        // Implementación de la lógica para actualizar un pedido en la base de datos

        this.entityManager.merge(detallePedido); // merge = actualizar un registro en la base de datos 

    }

    //Delete
    public void delete(Integer id) {
        // Implementación de la lógica para eliminar un pedido por su ID desde la base de datos
        
        DetallePedido detallePedido = this.read(id); //se llama al metodom read para obtener el pedido a eliminar
        this.entityManager.remove(detallePedido); // remove = eliminar un registro en la base de datos por su ID

    }

    //JPQL
    @Override
    public Optional<DetallePedido> readByLote(String lote) {
        TypedQuery<DetallePedido> query = this.entityManager.createQuery("SELECT dp FROM DetallePedido dp WHERE dp.lote = :loteVariable", DetallePedido.class);
        query.setParameter("loteVariable", lote);
        return Optional.ofNullable(query.getSingleResult());
    }

    @Override
    public List<DetallePedido> readAllLotes() {
        TypedQuery<DetallePedido> query = this.entityManager.createQuery("SELECT dp FROM DetallePedido dp", DetallePedido.class);
        return query.getResultList();
    }

    //Native

    @Override
    public Optional<DetallePedido> readByLoteNative(String lote) {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM detalle_pedidos dp WHERE dp.dtll_lote = :loteVariable", DetallePedido.class);
        query.setParameter("loteVariable", lote);
        return Optional.ofNullable((DetallePedido)query.getSingleResult());
    }

    @Override
    public List<DetallePedido> readAllLotesNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM detalle_pedidos", DetallePedido.class);
        return query.getResultList();
    }

    //Named
    //@NamedQuery (name="DetallePedido.buscarPorLote", query="SELECT pd FROM DetallePedido pd WHERE pd.lote = :lote"),
    
    @Override
    public Optional<DetallePedido> readByLoteNamed(String lote) {
        TypedQuery<DetallePedido> query = this.entityManager.createNamedQuery("DetallePedido.buscarPorLote",DetallePedido.class);
        query.setParameter("lote", lote);
        DetallePedido detallePedido = null;
        if(!query.getResultList().isEmpty()){
            detallePedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    //@NamedQuery (name="DetallePedido.bsucarPorCiudad", query="SELECT pd FROM DetallePedido pd WHERE pd.ciudad= :ciudad")
    @Override
    public Optional<DetallePedido> readByCityNamed(String ciudad) {
        TypedQuery<DetallePedido> query= this.entityManager.createNamedQuery("DetallePedido.bsucarPorCiudad", DetallePedido.class);
        query.setParameter("ciudad", ciudad);
        DetallePedido detallePedido = null;
        if(!query.getResultList().isEmpty()){
            detallePedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    //NamedNative
    //@NamedQuery (name="DetallePedido.buscarPorLoteNamedNative", query="SELECT * FROM pedidos p WHERE p.dtll_lote = :lote", resultClass = DetallePedido.class),
    
    @Override
    public Optional<DetallePedido> readByLoteNamedNative(String lote) {
        TypedQuery<DetallePedido> query = this.entityManager.createNamedQuery("DetallePedido.buscarPorLoteNamedNative", DetallePedido.class);
        query.setParameter("lote", lote);
        DetallePedido detallePedido = null;
        if(!query.getResultList().isEmpty()){
            detallePedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    //@NamedQuery (name="DetallePedido.buscarPorCiudadNamedNative", query="SELECT * FROM pedidos p WHERE p.dtll_ciudad = :ciudad", resultClass = DetallePedido.class)
    @Override
    public Optional<DetallePedido> readByCityNamedNative(String ciudad) {
        TypedQuery<DetallePedido> query = this.entityManager.createNamedQuery("DetallePedido.buscarPorCiudadNamedNative", DetallePedido.class);
        query.setParameter("ciudad", ciudad);
        DetallePedido detallePedido = null;
        if(!query.getResultList().isEmpty()){
            detallePedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    //Criteria

    @Override
    public Optional<DetallePedido> readByLoteCriteria(String lote) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<DetallePedido> queryC = builder.createQuery(DetallePedido.class);
        Root<DetallePedido> entidad = queryC.from(DetallePedido.class);
        Predicate condicion = builder.equal(entidad.get("lote"), lote);

        queryC.select(entidad).where(condicion);

        TypedQuery<DetallePedido> typedQuery = this.entityManager.createQuery(queryC);
        DetallePedido detallePedido = null;
        if(!typedQuery.getResultList().isEmpty()){
            detallePedido = typedQuery.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public List<DetallePedido> readByLoteDinamic(String pais, String ciudad, String lote) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<DetallePedido> queryCriteria = builder.createQuery(DetallePedido.class);
        Root<DetallePedido> entidad = queryCriteria.from(DetallePedido.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(pais!=null){
            Predicate condicionPais = builder.equal(entidad.get("pais"), pais);
            condiciones.add(condicionPais);
        }

        if(pais!=null){
            Predicate condicionCiudad = builder.equal(entidad.get("ciudad"), ciudad);
            condiciones.add(condicionCiudad);
        }

        if(lote!=null){
            Predicate condicionLote = builder.equal(entidad.get("lote"), lote);
            condiciones.add(condicionLote);
        }
        queryCriteria.select(entidad).where(condiciones);

        TypedQuery<DetallePedido> query = this.entityManager.createQuery(queryCriteria);
        return query.getResultList();
    }



}
