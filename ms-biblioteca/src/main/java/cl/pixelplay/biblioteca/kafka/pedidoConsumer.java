package cl.pixelplay.biblioteca.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class pedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "biblioteca-group")
    public void desbloquearJuegoDigital(String mensaje) {
        System.out.println("[Biblioteca] Pedido procesado. Desbloqueando juego en la cuenta del usuario: " + mensaje);
    }
}
