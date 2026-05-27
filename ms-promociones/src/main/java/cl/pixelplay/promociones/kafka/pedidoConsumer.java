package cl.pixelplay.promociones.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class pedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "promociones-group")
    public void procesarPromocionYFidelidad(String mensaje) {
        System.out.println("[Promociones] Calculando Pixel-Points de recompensa para el cliente: " + mensaje);
    }
}