package cl.pixelplay.resenas.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class pedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "resenas-group")
    public void registrarPermisoResenaVerificada(String mensaje) {
        System.out.println("[Reseñas] Otorgando permiso de 'Compra Verificada' para calificar el juego: " + mensaje);
    }
}