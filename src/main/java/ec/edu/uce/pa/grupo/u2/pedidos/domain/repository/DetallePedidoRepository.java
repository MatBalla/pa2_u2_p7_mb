package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.DetallePedido;

public interface DetallePedidoRepository {
//Create
    public void create(DetallePedido detallePedido);

    //Read por id
    public DetallePedido read(Integer id);

    //Update
    public void update(DetallePedido detallePedido);

    //Delete
    public void delete(Integer id);

    //JPQL
    public Optional<DetallePedido> readByLote(String lote);
    public List<DetallePedido> readAllLotes();

    //Native
    public Optional<DetallePedido> readByLoteNative(String lote);
    public List<DetallePedido> readAllLotesNative();

    //Named
    public Optional<DetallePedido> readByLoteNamed(String lote);
    public Optional<DetallePedido> readByCityNamed(String ciudad);

    //NamedNative
    public Optional<DetallePedido> readByLoteNamedNative(String lote);
    public Optional<DetallePedido> readByCityNamedNative(String ciudad);

    //Criteria
    public Optional<DetallePedido> readByLoteCriteria(String lote);

    //Dinamico
    public List<DetallePedido> readByLoteDinamic(String pais, String ciudad, String lote);



}
