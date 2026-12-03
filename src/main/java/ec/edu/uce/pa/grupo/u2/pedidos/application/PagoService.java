package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PagoRepository;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional // Se indica que los métodos de esta clase se ejecutarán dentro de una transacción
public class PagoService {

    @Inject 
    private PagoRepository pagoRepository;

    public void guardar(Pago pago){
        this.pagoRepository.create(pago);
    }

    public Pago buscarPorId(Integer id){
        return this.pagoRepository.read(id);
    }

    public void actualizar(Pago pago){
        this.pagoRepository.update(pago);
    }

    public void eliminar(Integer id){
        this.pagoRepository.delete(id);
    }

    //JPQL

    public Optional<Pago> buscarPorTurno(String turno){
        return this.pagoRepository.readByRow(turno);
    }

    public List<Pago> buscarTodoTurno(){
        return this.pagoRepository.readByRowAll();
    }

    //Native

    public Optional<Pago> buscarPorTurnoNative(String turno){
        return this.pagoRepository.readByRowNative(turno);
    }

    public List<Pago> buscarTodoTurnoNative(){
        return this.pagoRepository.readByRowAllNative();
    }

    //Named
    public Optional<Pago> buscarPorTurnoNamed(String turno){
        return this.pagoRepository.readByRowNamed(turno);
    }

    public Optional<Pago> buscarPorEstadoNamed(String estado){
        return this.pagoRepository.readByStateNamed(estado);
    }

    //NamedNative
    public Optional<Pago> buscarPorTurnoNamedNative(String turno){
        return this.pagoRepository.readByRowNamedNative(turno);
    }

    public Optional<Pago> buscarPorEstadoNamedNative(String estado){
        return this.pagoRepository.readByStateNamedNative(estado);
    }

    //Criteria
    public Optional<Pago> buscarPorTurnoCriteria(String turno){
        return this.pagoRepository.readyByRowCriteria(turno);
    }

    //Dinamico
    public List<Pago> buscarTodoDinamico(String a, Double b, String c){
        return this.pagoRepository.readyAllDinamico(a, b, c);
    }


}
