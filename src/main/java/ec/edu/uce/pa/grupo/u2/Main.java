package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;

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
    DetallePedidoService detallePedidoService;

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
        //CREATE(guardar)

        Pedido pedido = new Pedido();
        pedido.setProducto("Producto de prueba");
        pedido.setPrecio(500.0);
        pedido.setFecha(LocalDateTime.now());
        this.pedidoService.guardar(pedido);

        //READ(buscar)
        Pedido pedido1 = this.pedidoService.buscarPorId(2);
        System.out.println("Pedido encontrado: " + pedido1);

        //UPDATE (actualizar)
        pedido1.setPrecio(300.0);
        this.pedidoService.actualizar(pedido1);

        //DELETE(borrar)
        this.pedidoService.eliminar(pedido1.getId());
 */
/*
        //Cliente

        Cliente cliente = new Cliente();
        cliente.setNombre("Ismael");
        cliente.setTelefono("0987654321");
        cliente.setDireccion("Avenida Universitaria");
        cliente.setCorreo("ismael@gmail.com");
        this.clienteService.guardar(cliente);

        Cliente cliente1 = this.clienteService.buscarPorId(1);
        System.out.println("Pedido encontrado: " + cliente1);

        cliente1.setTelefono("0981234567");
        this.clienteService.actualizar(cliente1);

        this.pedidoService.eliminar(cliente1.getId());
 */
/* 
        //DetallePedido
        DetallePedido detallePedido = new DetallePedido();
        detallePedido.setCantidad(10);
        detallePedido.setCiudad("Quito");
        detallePedido.setPais("Ecuador");
        detallePedido.setPrecioUnitario(12.0);
        this.detallePedidoService.guardar(detallePedido);

        DetallePedido detallePedido1 = this.detallePedidoService.buscarPorId(1);
        System.out.println("Detalle del pedido encontrado: "+detallePedido1);

        detallePedido1.setCantidad(8);
        this.detallePedidoService.actualizar(detallePedido1);

        this.detallePedidoService.eliminar(detallePedido1.getId());
*/
/*
        //Pago

        Pago pago = new Pago();
        pago.setEstado("Pagado");
        pago.setFechaPago("01/12/2026");
        pago.setMetodoPago("Transferencia");
        pago.setMonto(20.0);
        pagoService.guardar(pago);

        Pago pago1 = this.pagoService.buscarPorId(1);
        System.out.println("Pago encontrado: "+ pago1);

        pago1.setMonto(35.0);
        this.pagoService.actualizar(pago1);

        this.pagoService.eliminar(pago1.getId());
 */
 
        //Producto
        Producto producto = new Producto();
        producto.setCantidad(30);
        producto.setDescripcion("Camsietas oversize");
        producto.setNombre("Camisetas");
        producto.setPrecio(15.0);
        this.productoService.guardar(producto);
 
        Producto producto1 = this.productoService.leer(3);
        System.out.println("Producto encotnrado: "+ producto1);

        producto1.setCantidad(20);
        this.productoService.actualizar(producto1);

        this.productoService.borrar(producto1.getId());










        return 0;
    }

}
