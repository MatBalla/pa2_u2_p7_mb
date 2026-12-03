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

/*
        //Pedidos
        //Criteria Api Query
        Optional<Pedido> pedidoByNumberCriteria = this.pedidoService.buscarPorNumeroCriteria("1");
        if(pedidoByNumberCriteria.isPresent()){
            System.out.println("Criteria -> Pedido encontrado por número:" + pedidoByNumberCriteria.get());
        }else{
            System.out.println("Pedido no enconrtado por número");
        }

        //Query dinamico
        //Select *
        List<Pedido> pedidoByNumberDinamico = this.pedidoService.todoDinamico("2", "Play5", 1000.0);
        System.out.println(pedidoByNumberDinamico.toString());
 */
/*
        //Clientes
        //Criteria
        Optional<Cliente> pedidoByIdentification = this.clienteService.buscarPorCedulaCriteria("12");
        if(pedidoByIdentification.isPresent()){
            System.out.println("Criteria -> Cliente encontrado por su cedula: " + pedidoByIdentification.get());
        }else{
            System.out.println("Criteria -> Cliente no encontrado por su cédula");
        }

        //Dinamico
        List<Cliente> pedidoTodoDinamico = this.clienteService.buscarTodoDinamico(null, null, null);
        System.out.println(pedidoTodoDinamico.toString());
*/
/* 
        //Detalle Pedido
        Optional<DetallePedido> readyByIdentification = this.detallePedidoService.buscarPorLoteCriteria("25");
        if(readyByIdentification.isPresent()){
            System.out.println("Criteria -> El detalle pedido se encontró por su lote: "+ readyByIdentification.get());
        }else{
            System.out.println("Criteria -> El detalle pedido no se encontró por su cedula");
        }

        //Dinamico
        List<DetallePedido> readAllDinamic = this.detallePedidoService.buscarTodoDinamico(null, null, null);
        System.out.println(readAllDinamic.toString());
*/

        //Pago
/*
        Optional<Pago> readByRow = this.pagoService.buscarPorTurnoCriteria("100");
        if(readByRow.isPresent()){
            System.out.println("Criteria -> El pago se encontró por su turno: "+ readByRow.get());
        }else{
            System.out.println("Criteria -> El pedido no se encontró por su turno");
        }

        //Dinamico
        List<Pago> readAllDinamic = this.pagoService.buscarTodoDinamico(null, null, null);
        System.out.println(readAllDinamic.toString());
*/

        //Producto
        Optional<Producto> readyByBox = this.productoService.buscarPorCajaCriteria("15");
        if(readyByBox.isPresent()){
            System.out.println("Criteria -> El producto se ha encontrado por la caja: " + readyByBox.get());
        }else{
            System.out.println("Criteria -> El Producto no se ha encontrado por su caja");
        }
        
        //Dinamico
        List<Producto> readyAllDinamic = this.productoService.buscarTodoDinamico(null, null, null);
        System.out.println(readyAllDinamic.toString());

        
 
        return 0;
    }

}
