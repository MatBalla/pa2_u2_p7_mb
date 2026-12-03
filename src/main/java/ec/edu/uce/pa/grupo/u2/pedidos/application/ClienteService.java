package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.ClienteRepository;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped 
@Transactional // Se indica que los métodos de esta clase se ejecutarán dentro de una transacción
public class ClienteService {

    @Inject 
    private ClienteRepository clienteRepository;

    public void guardar(Cliente cliente){
        this.clienteRepository.create(cliente);
    }

    public Cliente buscarPorId(Integer id){
        return this.clienteRepository.read(id);
    }

    public void actualizar(Cliente cliente){
        this.clienteRepository.update(cliente);
    }

    public void eliminar(Integer id){
        this.clienteRepository.delete(id);
    }

    //JPQL
    public Optional<Cliente> buscarCedula(String cedula){
        return this.clienteRepository.readByIdentification(cedula);
    }

    public List<Cliente> buscarTodo(){
        return this.clienteRepository.readAll();
    }

    //Native

    public Optional<Cliente> buscarCedulaNative(String cedula){
        return this.clienteRepository.readyByIdentificationNative(cedula);
    }

    public List<Cliente> buscarTodoNative(){
        return this.clienteRepository.readAllIdentificationsNative();
    }

    //Named
    public Optional<Cliente> buscarCedulaNamed(String cedula){
        return this.clienteRepository.readyByIdentificationNamed(cedula);
    }

    public Optional<Cliente> buscarCorreoNamed(String correo){
        return this.clienteRepository.readyByEmailNamed(correo);
    }

    //NamedNative
    public Optional<Cliente> buscarCedulaNamedNative(String cedula){
        return this.clienteRepository.readyByIdentificationNamedNative(cedula);
    }

    public Optional<Cliente> buscarCorreoNamedNative(String correo){
        return this.clienteRepository.readyByEmailNamedNative(correo);
    }

    //Criteria
    public Optional<Cliente> buscarPorCedulaCriteria(String cedula){
        return this.clienteRepository.readByIdentificationCriteria(cedula);
    }

    //Dinamico
    public List<Cliente> buscarTodoDinamico(String a, String b, String c){
        return this.clienteRepository.readAllDinamic(a, b, c);
    }

}

