package cl.pixelplay.pedidos.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class pedidoProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final String TOPIC = "pedido-creado-topic";

    public void enviarEventoPedidoCreado(Long pedidoId) {
        String mensaje = "{\"pedidoId\":" + pedidoId + "}";
        
        kafkaTemplate.send(TOPIC, mensaje);
        
        // 2. EL LOG PROFESIONAL
        log.info("[ms-pedidos] Orden de compra registrada. Evento publicado en el topic '{}' para el ID: {}", TOPIC, pedidoId);
    }
}