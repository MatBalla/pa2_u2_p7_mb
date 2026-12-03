package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.DetallePedidoRepository;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional // Se indica que los métodos de esta clase se ejecutarán dentro de una transacción
public class DetallePedidoService {

    @Inject 
    private DetallePedidoRepository detallePedidoRepository;

    public void guardar(DetallePedido detallePedido){
        this.detallePedidoRepository.create(detallePedido);
    }

    public DetallePedido buscarPorId(Integer id){
        return this.detallePedidoRepository.read(id);
    }

    public void actualizar(DetallePedido detallePedido){
        this.detallePedidoRepository.update(detallePedido);
    }

    public void eliminar(Integer id){
        this.detallePedidoRepository.delete(id);
    }

    //JPQL
    public Optional<DetallePedido> buscarPorLote(String lote){
        return this.detallePedidoRepository.readByLote(lote);
    }

    public List<DetallePedido> buscarTodosLotes(){
        return this.detallePedidoRepository.readAllLotes();
    }

    //Native
    public Optional<DetallePedido> buscarPorLoteNative(String lote){
        return this.detallePedidoRepository.readByLoteNative(lote);
    }

    public List<DetallePedido> buscarTodosLotesNative(){
        return this.detallePedidoRepository.readAllLotesNative();
    }

    //Named
    public Optional<DetallePedido> buscarPorLoteNamed(String lote){
        return this.detallePedidoRepository.readByLoteNamed(lote);
    }

    public Optional<DetallePedido> buscarPorCiudadNamed(String ciudad){
        return this.detallePedidoRepository.readByCityNamed(ciudad);
    }

    //NamedNative
    public Optional<DetallePedido> buscarPorLoteNamedNative(String lote){
        return this.detallePedidoRepository.readByLoteNamedNative(lote);
    }

    public Optional<DetallePedido> buscarPorCiudadNamedNative(String ciudad){
        return this.detallePedidoRepository.readByCityNamedNative(ciudad);
    }

    //Criteria
    public Optional<DetallePedido> buscarPorLoteCriteria(String lote){
        return this.detallePedidoRepository.readByLoteCriteria(lote);
    }

    //Dinamico
    public List<DetallePedido> buscarTodoDinamico(String a, String b, String c){
        return this.detallePedidoRepository.readByLoteDinamic(a, b, c);
    }


}
