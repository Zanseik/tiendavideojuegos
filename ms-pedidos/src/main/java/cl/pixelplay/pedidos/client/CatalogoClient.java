package cl.pixelplay.pedidos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-catalogo", url = "http://localhost:8081")
public interface CatalogoClient {

    @GetMapping("/catalogo/{id}")
    Object obtenerCatalogo(@PathVariable Long id);
}
