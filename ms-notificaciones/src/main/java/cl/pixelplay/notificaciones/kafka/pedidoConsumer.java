package cl.pixelplay.notificaciones.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class pedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "notificaciones-group")
    public void enviarCorreoConfirmacion(String mensaje) {
        System.out.println("[Notificaciones] Pedido confirmado. Enviando correo con boleta al cliente: " + mensaje);
    }
}