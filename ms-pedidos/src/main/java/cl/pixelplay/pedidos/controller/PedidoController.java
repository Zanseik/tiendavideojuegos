package cl.pixelplay.pedidos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.pixelplay.pedidos.client.PromocionClient;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PromocionClient promocionClient;

    // Cuando entres aquí, Pedidos llamará a Promociones usando Feign
    @GetMapping("/probar-cupon/{codigo}")
    public String probarCuponDesdePedidos(@PathVariable String codigo) {
        return "Pedidos dice: Le pregunté a Promociones y la respuesta es -> " 
                + promocionClient.buscarPromocionPorCodigo(codigo);
    }
}