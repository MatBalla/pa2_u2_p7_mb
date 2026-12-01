package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.ClienteService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.DetallePedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PagoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.application.ProductoService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Producto;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain 
public class Main implements QuarkusApplication{
    @Inject 
    private PedidoService pedidoService;

    @Inject 
    private ClienteService clienteService;

    @Inject 
    private DetallePedidoService detallePedidoService;

    @Inject 
    private PagoService pagoService;

    @Inject 
    private ProductoService productoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Quarkus creado");
        //Pedidos
/*
        
        //READ BY NUMBER
        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumero("5");
        if(pedidoByNumber.isPresent()){
            System.out.println("Pedido encontrado por número:" + pedidoByNumber.get());
        }else{
            System.out.println("Pedido no enconrtado por número");
        }

        //READ ALL
        List<Pedido> pedidoTotal = this.pedidoService.todo();
        System.out.println(pedidoTotal.toString());
 */

        //Clientes
 
 /*
        //Leer cedula
        Optional<Cliente> cliente = this.clienteService.buscarCedulaNative("13");
        if(cliente.isPresent()){
            System.out.println("Cliente encontrado por su cédula: "+ cliente.get());
        }else{
            System.out.println("Cliente no encontrado por su cédula");
        }

        //Leer todos
        List<Cliente> clienteT = this.clienteService.buscarTodoNative();
        System.out.println(clienteT.toString());
*/

        //Detalle Pedido
/*

        Optional<DetallePedido> detallePedido = this.detallePedidoService.buscarPorLoteNative("24");
        if(detallePedido.isPresent()){
            System.out.println("El detalle del pedido ha sido encontrado por su lote: "+ detallePedido.get());
        }else{
            System.out.println("No se ha podido encontrar el Detalle Pedido por su lote");
        }

        List<DetallePedido> detallePedidoTodo = this.detallePedidoService.buscarTodosLotesNative();
        System.out.println(detallePedidoTodo.toString());
 */

        //Pago
/*
        Optional<Pago> pago = this.pagoService.buscarPorTurnoNative("101");
        if(pago.isPresent()){
            System.out.println("Se ha encontrado el pago por su turno: "+pago.get());
        }else{
            System.err.println("No se ha encontrado el pago por su turno");
        }

        List<Pago> pagoT = this.pagoService.buscarTodoTurnoNative();
        System.out.println(pagoT.toString());
 */

        //Producto

        Optional<Producto> producto = this.productoService.buscarPorCajaNtive("15");
        if(producto.isPresent()){
            System.out.println("Se ha encontrado el producto por su caja: "+ producto.get());
        }else{
            System.out.println("No se jha podido encontrar el producto por su caja ");
        }

        List<Producto> productoT = this.productoService.buscarTodosCajaNative();
        System.out.println(productoT.toString());
 

        return 0;
    }

}
