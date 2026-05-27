package cl.pixelplay.usuarios.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class pedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "usuarios-group")
    public void vincularPedidoAUsuario(String mensaje) {
        System.out.println("[Usuarios] Actualizando historial de compras y métricas en la cuenta del gamer: " + mensaje);
    }
}