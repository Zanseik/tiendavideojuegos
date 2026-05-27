package cl.pixelplay.soporte.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class pedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "soporte-group")
    public void registrarGarantiaPosventa(String mensaje) {
        System.out.println("[Soporte] Activando póliza de garantía y asistencia técnica para la compra: " + mensaje);
    }
}