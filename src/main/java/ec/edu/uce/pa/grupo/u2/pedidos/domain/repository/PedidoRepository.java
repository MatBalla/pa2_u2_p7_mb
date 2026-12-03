package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;
//Define los métodos para interctuar con la Entidad
//Por cada entidad un repositorio

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {
    
    //Create
    public void create(Pedido pedido);

    //Read por id
    public Optional<Pedido> read(Integer id);

    //Update
    public void update(Pedido pedido);

    //Delete
    public void delete(Integer id);


    //JPQL
    public Optional<Pedido> readByNumber(String numero);
    public List<Pedido> readAll();

    //Native
    public Optional<Pedido> readNativeNumber(String numero);
    public List<Pedido> readNativeAll();

    //Named
    public Optional<Pedido> readNativeNumberNamed(String numero);
    public Optional<Pedido> readByProductNamed(String producto);

    //NamedNative
    public Optional<Pedido> readNativeNumberNamedNative(String numero);
    public Optional<Pedido> readNativeProductNamedNative(String producto);
    
    //Criteria Query
    public Optional<Pedido> readNativeNumberCriteria(String numero);

    //Query dinamico
    public List<Pedido> readNativeAllFiltros(String numero, String producto, Double precioMinimo);

}
