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
        Optional<Pedido> pedidoByNumberNative = this.pedidoService.buscarPorNumeroNamedNative("1");
        if(pedidoByNumberNative.isPresent()){
            System.out.println("Pedido encontrado por número:" + pedidoByNumberNative.get());
        }else{
            System.out.println("Pedido no enconrtado por número");
        }


        Optional<Pedido> pedidoByProductNative = this.pedidoService.buscarPorProductoNamedNative("Laptop");
        if(pedidoByProductNative.isPresent()){
            System.out.println("Pedido encontrado por producto:" + pedidoByNumberNative.get());
        }else{
            System.out.println("Pedido no enconrtado por producto");
        }
 */
        //Clientes
/*
        Optional<Cliente> clienteCedula = this.clienteService.buscarCedulaNamedNative("12");
        if(clienteCedula.isPresent()){
            System.out.println("Cliente encontrado por su cedula: " + clienteCedula.get());
        }else{
            System.out.println("Cliente no encontrado por su cedula");
        }

        Optional<Cliente> clienteCorreo = this.clienteService.buscarCorreoNamedNative("pedro@gmail.com");
        if(clienteCorreo.isPresent()){
            System.out.println("Cliente encontrado por su correo: "+ clienteCedula.get());
        }else{
            System.out.println("Cliente no encontrado por su correo");
        }
 */

        //Detalle Pedido
/*
        Optional<DetallePedido> detallePedidoC = this.detallePedidoService.buscarPorCiudadNamedNative("Quito");
        if(detallePedidoC.isPresent()){
            System.out.println("Se ha encontrado el Detalle Pedido por ciudad: "+ detallePedidoC.get());
        }else{
            System.out.println("No se ha podido encontrar el Detalle Pedido por ciudad");
        }

        Optional<DetallePedido> detallePedidoL = this.detallePedidoService.buscarPorLoteNamedNative("25");
        if(detallePedidoL.isPresent()){
            System.out.println("El Detalle Pedido se ha encontrado por el lote: "+ detallePedidoL.get());
        }else{
            System.out.println("El Detalle Pedido no se ha encontrado por el lote");
        }
*/

        //Pago
/*
        Optional<Pago> pagoT = this.pagoService.buscarPorTurnoNamedNative("100");
        if(pagoT.isPresent()){
            System.out.println("Se ha encontrado el Pago por turno: "+ pagoT.get());
        }else{
            System.out.println("No se ha encontrado el Pago por turno");
        }

        Optional<Pago> pagoE = this.pagoService.buscarPorEstadoNamedNative("Pagado");
        if(pagoE.isPresent()){
            System.out.println("Se ha encontrado el Pago por estado: "+ pagoE.get());
        }else{
            System.out.println("No se ha encontrado el Pago por estado");
        }
*/

        //Producto

        Optional<Producto> productoC = this.productoService.buscarPorCajaNamedNative("20");
        if(productoC.isPresent()){
            System.out.println("El producto se encontro por la caja: "+ productoC.get());
        }else{
            System.out.println("El producto no se encontro por la caja");
        }

        Optional<Producto> productoN = this.productoService.buscarPorNombreNamedNative("Vans Old");
        if(productoN.isPresent()){
            System.out.println("El prodcuto se ha encontrado por su nombre: "+ productoN.get());
        }else{
            System.out.println("El prodcuto no se ha encontrado por su nombre");
        }
 
        return 0;
    }

}
