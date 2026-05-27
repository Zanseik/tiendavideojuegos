package cl.pixelplay.catalogo.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "catalogo-group")
    public void actualizarEstadisticasCatalogo(String mensaje) {
        System.out.println("[Catálogo] Pedido registrado. Sumando venta a las estadísticas del juego: " + mensaje);
    }
}