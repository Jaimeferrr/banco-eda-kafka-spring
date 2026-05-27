package com.banco.alertatransacciones.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AlertaConsumer {

    @KafkaListener(topics = "transacciones-topic", groupId = "banco-alertas-group")
    public void procesarEventoTransaccion(String mensaje) {
        System.out.printf("\n[CONSUMIDOR KAFKA] Nuevo evento recibido para analizar: " + mensaje);
        try {
            String[] partes = mensaje.split(",");
            String stringCantidad = partes[2].split(":")[1];
            BigDecimal cantidad = new BigDecimal(stringCantidad);
            BigDecimal limiteFraude = new BigDecimal("10000.00");
            if (cantidad.compareTo(limiteFraude) >= 0){
                System.err.println("🚨 [ALERTA DE FRAUDE] ¡Atención! Transacción sospechosa detectada.");
                System.err.println("   Cantidad muy elevada: $" + cantidad + ". Se notificará al equipo de seguridad.");
            } else {
                System.out.println("✅ [NOTIFICACIÓN] Transacción legítima dentro de los límites. Enviando email de confirmación al cliente...");
            }

        } catch (Exception e) {
            System.out.println("❌ Error al procesar el mensaje en el consumidor: " + e.getMessage());
        }
            }
        }



