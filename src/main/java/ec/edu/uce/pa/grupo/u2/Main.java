package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain 
public class Main implements QuarkusApplication{
    @Inject 
    private PedidoService pedidoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("Quarkus creado");


        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumeroNamed("5");
        if(pedidoByNumber.isPresent()){
            System.out.println("Pedido encontrado por número:" + pedidoByNumber.get());
        }else{
            System.out.println("Pedido no enconrtado por número");
        }


        Optional<Pedido> pedidoByProduct = this.pedidoService.buscarPorProductoNamed("3");
        if(pedidoByProduct.isPresent()){
            System.out.println("Pedido encontrado por número:" + pedidoByProduct.get());
        }else{
            System.out.println("Pedido no enconrtado por número");
        }


        

        return 0;
    }

}
