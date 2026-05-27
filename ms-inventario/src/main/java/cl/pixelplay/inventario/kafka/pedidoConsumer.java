package cl.pixelplay.inventario.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class pedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "inventario-group")
    public void procesarInventario(String mensaje) {
        System.out.println("[Inventario] Pedido recibido. Reduciendo stock físico del videojuego: " + mensaje);
    }
}