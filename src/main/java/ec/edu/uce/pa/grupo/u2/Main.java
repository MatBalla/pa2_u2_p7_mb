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
        //READ(buscar)
        Optional<Pedido> pedido = this.pedidoService.buscarPorId(5);
        if(pedido.isPresent()){
            System.out.println("Pedido encontrado por número:" + pedido.get());
            //Dentro de aqui se hacen las operaciones crud
            //this.pedidoService.eliminar(6); //eliminar por id
            
            //Actualizar un dato
            //Pedido pedidoEncontrado = pedido.get();
            //pedidoEncontrado.setNumero("5");
            //this.pedidoService.actualizar(pedidoEncontrado);
        }else{
            System.out.println("Pedido no enconrtado por número");
        }
        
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
        //Agregar cliente
        Cliente cliente = new Cliente();
        cliente.setNombre("Pedro");
        cliente.setTelefono("0932424242");
        cliente.setCorreo("pedro@gmail.com");
        cliente.setDireccion("Valle de los Chillos");
        cliente.setCedula("13");

        this.clienteService.guardar(cliente);
 
        //Leer cedula
        Optional<Cliente> cliente = this.clienteService.buscarCedula("13");
        if(cliente.isPresent()){
            System.out.println("Cliente encontrado por su cédula: "+ cliente.get());
        }else{
            System.out.println("Cliente no encontrado por su cédula");
        }

        //Leer todos
        List<Cliente> clienteT = this.clienteService.buscarTodo();
        System.out.println(clienteT.toString());
 */

        //Detalle Pedido
/* 
        DetallePedido detallePedido = new DetallePedido();
        detallePedido.setCantidad(15);
        detallePedido.setCiudad("Guasmo");
        detallePedido.setPais("Guayaquil");
        detallePedido.setPrecioUnitario(34.0);
        detallePedido.setLote("25");

        this.detallePedidoService.guardar(detallePedido);

        Optional<DetallePedido> detallePedido = this.detallePedidoService.buscarPorLote("24");
        if(detallePedido.isPresent()){
            System.out.println("El detalle del pedido ha sido encontrado por su lote: "+ detallePedido.get());
        }else{
            System.out.println("No se ha podido encontrar el Detalle Pedido por su lote");
        }

        List<DetallePedido> detallePedidoTodo = this.detallePedidoService.buscarTodosLotes();
        System.out.println(detallePedidoTodo.toString());
*/

        //Pago
/*
        Pago pago = new Pago();
        pago.setEstado("Deuda");
        pago.setFechaPago("03/12/2026");
        pago.setMetodoPago("No-definido");
        pago.setMonto(121.0);
        pago.setTurno("101");
        this.pagoService.guardar(pago);
 
        Optional<Pago> pago = this.pagoService.buscarPorTurno("101");
        if(pago.isPresent()){
            System.out.println("Se ha encontrado el pago por su turno: "+pago.get());
        }else{
            System.err.println("No se ha encontrado el pago por su turno");
        }

        List<Pago> pagoT = this.pagoService.buscarTodoTurno();
        System.out.println(pagoT.toString());
*/

        //Producto
/*
        Producto producto = new Producto();
        producto.setCantidad(53);
        producto.setNombre("Vans Old");
        producto.setPrecio(150.0);
        producto.setDescripcion("Zapatillas para skate y calle");
        producto.setCaja("20");
        this.productoService.guardar(producto);
 */

        Optional<Producto> producto = this.productoService.buscarPorCaja("15");
        if(producto.isPresent()){
            System.out.println("Se ha encontrado el producto por su caja: "+ producto.get());
        }else{
            System.out.println("No se jha podido encontrar el producto por su caja ");
        }

        List<Producto> productoT = this.productoService.buscarTodosCaja();
        System.out.println(productoT.toString());


        return 0;
    }

}
