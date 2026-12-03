package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;


import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional // Se indica que los métodos de esta clase se ejecutarán dentro de una transacción
public class ProductoService {

    @Inject 
    private ProductoRepository productoRepository;

    public void guardar(Producto producto){
        this.productoRepository.create(producto);
    }

    public Producto buscarPorId(Integer id){
        return this.productoRepository.read(id);
    }

    public void actualizar(Producto producto){
        this.productoRepository.update(producto);
    }

    public void eliminar(Integer id){
        this.productoRepository.delete(id);
    }

    //JPQL
    public Optional<Producto> buscarPorCaja(String caja){
        return this.productoRepository.readByBox(caja);
    }

    public List<Producto> buscarTodosCaja(){
        return this.productoRepository.readAllBox();
    }

    //Native
    public Optional<Producto> buscarPorCajaNtive(String caja){
        return this.productoRepository.readByBoxNative(caja);
    }

    public List<Producto> buscarTodosCajaNative(){
        return this.productoRepository.readAllBoxNative();
    }

    //Named
    public Optional<Producto> buscarPorCajaNamed(String caja){
        return this.productoRepository.readByBoxNamed(caja);
    }

    public Optional<Producto> buscarPorNombreNamed(String nombre){
        return this.productoRepository.readByNameNamed(nombre);
    }

    //NamedNative
    public Optional<Producto> buscarPorCajaNamedNative(String caja){
        return this.productoRepository.readByBoxNamedNative(caja);
    }

    public Optional<Producto> buscarPorNombreNamedNative(String nombre){
        return this.productoRepository.readByNameNamedNative(nombre);
    }

    //Criteria
    public Optional<Producto> buscarPorCajaCriteria(String caja){
        return this.productoRepository.readyByBoxCriteria(caja);
    }

    //Dinamico
    public List<Producto> buscarTodoDinamico(String a, String b, Double c){
        return this.productoRepository.readyAllDinamic(a, b, c);
    }
    


}