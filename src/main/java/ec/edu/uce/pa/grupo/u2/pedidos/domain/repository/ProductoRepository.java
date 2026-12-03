package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;

public interface ProductoRepository {
//Create
    public void create(Producto producto);

    //Read por id
    public Producto read(Integer id);

    //Update
    public void update(Producto producto);

    //Delete
    public void delete(Integer id);

    //JPQL
    public Optional<Producto> readByBox(String caja);
    public List<Producto> readAllBox();

    //Native
    public Optional<Producto> readByBoxNative(String caja);
    public List<Producto> readAllBoxNative();

    //Named
    public Optional<Producto> readByBoxNamed(String caja);
    public Optional<Producto> readByNameNamed(String nombre);

    //NamedNative
    public Optional<Producto> readByBoxNamedNative(String caja);
    public Optional<Producto> readByNameNamedNative(String nombre);

    //Criteria
    public Optional<Producto> readyByBoxCriteria(String caja);

    //Dinamico
    public List<Producto> readyAllDinamic(String nombre, String caja, Double precio);
}
