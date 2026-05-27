package cl.pixelplay.pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "promociones-service")
public interface PromocionClient {

    @GetMapping("/api/promociones/{codigo}")
    String buscarPromocionPorCodigo(@PathVariable("codigo") String codigo);
}