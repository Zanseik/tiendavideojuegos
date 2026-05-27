package cl.pixelplay.promociones.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/promociones")
public class PromocionController {

    @GetMapping("/{codigo}")
    public String obtenerDescuento(@PathVariable String codigo) {
        if (codigo.equalsIgnoreCase("GAMER10")) {
            return "Cupón válido: Tienes un 10% de descuento en tu videojuego.";
        }
        return "Cupón no válido.";
    }
}