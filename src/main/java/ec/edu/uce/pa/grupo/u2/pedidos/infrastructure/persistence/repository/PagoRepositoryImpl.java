package ec.edu.uce.pa.grupo.u2.pedidos.infrastructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PagoRepository;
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
public class PagoRepositoryImpl implements PagoRepository{
@Inject 
    private EntityManager entityManager; // Inyección de la instancia de EntityManager para interactuar con la base de datos

    //Create
    public void create(Pago pago) {
        // Implementación de la lógica para crear un pedido en la base de datos
        this.entityManager.persist(pago); // persist = insertar un registro en la base de datos

    }

    //Read por id
    public Pago read(Integer id) {
        // Implementación de la lógica para leer un pedido por su ID desde la base de datos
        
        return this.entityManager.find(Pago.class, id); // find = buscar un registro en la base de datos por su ID
    }

    //Update
    public void update(Pago pago) {
        // Implementación de la lógica para actualizar un pedido en la base de datos

        this.entityManager.merge(pago); // merge = actualizar un registro en la base de datos 

    }

    //Delete
    public void delete(Integer id) {
        // Implementación de la lógica para eliminar un pedido por su ID desde la base de datos
        
        Pago pago = this.read(id); //se llama al metodom read para obtener el pedido a eliminar
        this.entityManager.remove(pago); // remove = eliminar un registro en la base de datos por su ID

    }

    @Override
    public Optional<Pago> readByRow(String turno) {
        TypedQuery<Pago> query = this.entityManager.createQuery("SELECT p FROM Pago p WHERE p.turno = :turnoVariable", Pago.class);
        query.setParameter("turnoVariable", turno);
        return Optional.ofNullable(query.getSingleResult());
    }

    @Override
    public List<Pago> readByRowAll() {
        TypedQuery<Pago> query = this.entityManager.createQuery("SELECT p FROM Pago p", Pago.class);
        return query.getResultList();
    }

    @Override
    public Optional<Pago> readByRowNative(String turno) {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM pagos p WHERE p.pago_turno = :turnoVariable", Pago.class);
        query.setParameter("turnoVariable", turno);
        return Optional.ofNullable((Pago)query.getSingleResult());
    }

    @Override
    public List<Pago> readByRowAllNative() {
        Query query = this.entityManager.createNativeQuery("SELECT * FROM pagos", Pago.class);
        return query.getResultList();
    }

    //Named
    //@NamedQuery (name="Pago.buscarPorTurno", query="SELECT p FROM Pago p WHERE p.turno = :turno"),
    @Override
    public Optional<Pago> readByRowNamed(String turno) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorTurno", Pago.class);
        query.setParameter("turno", turno);
        Pago pago = null;
        if(!query.getResultList().isEmpty()){
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    //@NamedQuery (name="Pago.buscarPorEstado", query="SELECT p FROM Pago p WHERE p.estado = :estado")
    @Override
    public Optional<Pago> readByStateNamed(String estado) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorEstado", Pago.class);
        query.setParameter("estado", estado);
        Pago pago = null;
        if(!query.getResultList().isEmpty()){
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);

    }

    //NamedNative
    //@NamedNativeQuery (name="Pago.buscarPorTurnoNamedNative", query="SELECT p FROM pagos p WHERE p.pago_turno = :turno", resultClass = Pago.class),
    
    @Override
    public Optional<Pago> readByRowNamedNative(String turno) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorTurnoNamedNative", Pago.class);
        query.setParameter("turno", turno);
        Pago pago = null;
        if(!query.getResultList().isEmpty()){
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    //@NamedNativeQuery (name="Pago.buscarPorEstadoNamedNative", query="SELECT p FROM pagos p WHERE p.pago_estado = :estado", resultClass = Pago.class)
    @Override
    public Optional<Pago> readByStateNamedNative(String estado) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorEstadoNamedNative", Pago.class);
        query.setParameter("estado", estado);
        Pago pago = null;
        if(!query.getResultList().isEmpty()){
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    //Criteria
    @Override
    public Optional<Pago> readyByRowCriteria(String turno) {
        //RECORDAR -> CCRPT
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pago> queryCriteriaQuery = builder.createQuery(Pago.class);
        Root<Pago> entidad = queryCriteriaQuery.from(Pago.class);
        //Si no recuerdas el nombre -> Predi(C)ate: c de condicion
        Predicate condicion = builder.equal(entidad.get("turno"), turno);

        queryCriteriaQuery.select(entidad).where(condicion);

        TypedQuery<Pago> query = this.entityManager.createQuery(queryCriteriaQuery);
        Pago pago = null;
        if(!query.getResultList().isEmpty()){
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);

        
    }

    //Dinamico
    @Override
    public List<Pago> readyAllDinamico(String estado, Double monto, String turno) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pago> queryCriteria = builder.createQuery(Pago.class);
        Root<Pago> entidad = queryCriteria.from(Pago.class);

        List<Predicate> condiciones = new ArrayList<>();

        if(estado!= null){
            Predicate condicionEstado = builder.equal(entidad.get("estado"), estado);
            condiciones.add(condicionEstado);
        }

        if(monto!=null){
            Predicate condicionMonto = builder.equal(entidad.get("monto"), monto);
            condiciones.add(condicionMonto);
        }

        if(turno!= null){
            Predicate condicionTurno = builder.equal(entidad.get("turno"), turno);
            condiciones.add(condicionTurno);
        }
        queryCriteria.select(entidad).where(condiciones);

        TypedQuery<Pago> query = this.entityManager.createQuery(queryCriteria);
        return query.getResultList();
    }

}
