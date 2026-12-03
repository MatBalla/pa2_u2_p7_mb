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

        //Named

        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumeroNamed("5");
        if(pedidoByNumber.isPresent()){
            System.out.println("Pedido encontrado por número:" + pedidoByNumber.get());
        }else{
            System.out.println("Pedido no enconrtado por número");
        }


        Optional<Pedido> pedidoByProduct = this.pedidoService.buscarPorProductoNamed("3");
        if(pedidoByProduct.isPresent()){
            System.out.println("Pedido encontrado por producto:" + pedidoByProduct.get());
        }else{
            System.out.println("Pedido no enconrtado por producto");
        }


        //NamedNative
        Optional<Pedido> pedidoByNumberNative = this.pedidoService.buscarPorNumeroNamedNative("5");
        if(pedidoByNumberNative.isPresent()){
            System.out.println("Pedido encontrado por número:" + pedidoByNumber.get());
        }else{
            System.out.println("Pedido no enconrtado por número");
        }


        Optional<Pedido> pedidoByProductNative = this.pedidoService.buscarPorProductoNamedNative("3");
        if(pedidoByProductNative.isPresent()){
            System.out.println("Pedido encontrado por producto:" + pedidoByProduct.get());
        }else{
            System.out.println("Pedido no enconrtado por producto");
        }

        //Criteria Api Query
        Optional<Pedido> pedidoByNumberCriteria = this.pedidoService.buscarPorNumeroCriteria("5");
        if(pedidoByNumberCriteria.isPresent()){
            System.out.println("Criteria -> Pedido encontrado por número:" + pedidoByNumberCriteria.get());
        }else{
            System.out.println("Pedido no enconrtado por número");
        }

        //Query dinamico
        List<Pedido> pedidoByNumberDinamico = this.pedidoService.todoDinamico("3", "3", null);
        System.out.println(pedidoByNumberDinamico.toString());

        //select *
        //uno vale
        //dos vale
        //tres vale
        //solo de una entidad hacer lo mismo



        

        return 0;
    }

}
