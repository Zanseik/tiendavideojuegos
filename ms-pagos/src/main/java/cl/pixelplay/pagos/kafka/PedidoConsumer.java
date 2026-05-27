package cl.pixelplay.pagos.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PedidoConsumer {
    @KafkaListener(topics = "pedido-creado-topic", groupId = "pagos-group")
    public void procesarTransaccion(String mensaje) {
        System.out.println("[Pagos] Generando orden de cobro y comprobante fiscal para la transacción: " + mensaje);
    }
}