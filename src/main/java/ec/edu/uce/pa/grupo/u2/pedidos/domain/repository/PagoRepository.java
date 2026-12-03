package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;

public interface PagoRepository {
    //Create
    public void create(Pago pago);

    //Read por id
    public Pago read(Integer id);

    //Update
    public void update(Pago pago);

    //Delete
    public void delete(Integer id);

    //JPQL
    public Optional<Pago> readByRow(String turno);
    public List<Pago> readByRowAll();

    //Native
    public Optional<Pago> readByRowNative(String turno);
    public List<Pago> readByRowAllNative();

    //Named
    public Optional<Pago> readByRowNamed(String turno);
    public Optional<Pago> readByStateNamed(String estado);

    //NamedNative
    public Optional<Pago> readByRowNamedNative(String turno);
    public Optional<Pago> readByStateNamedNative(String estado);

    //Criteria
    public Optional<Pago> readyByRowCriteria(String turno);

    //Dinamico
    public List<Pago> readyAllDinamico(String estado, Double monto, String turno);

}
