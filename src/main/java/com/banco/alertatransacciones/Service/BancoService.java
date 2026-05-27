package com.banco.alertatransacciones.Service;

import com.banco.alertatransacciones.Model.Transferencia;
import com.banco.alertatransacciones.Repository.TransferenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BancoService {

    @Autowired
    private TransferenciaRepository transferenciaRepository;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public Transferencia procesarTransferencia(Transferencia transferencia) {
        Transferencia transferenciaguardada = transferenciaRepository.save(transferencia);
        System.out.printf("Transferencia guardada en BD con id: " + transferenciaguardada.getId());
        String topic = "transacciones-topic";
        String clave = transferenciaguardada.getId().toString();
        String mensaje = String.format("Origen:%s, Destino:%s, Cantidad:%s",
        transferenciaguardada.getCuentaOrigen(),
        transferenciaguardada.getCuentaDestino(),
        transferenciaguardada.getCantidad());
        kafkaTemplate.send(topic, clave, mensaje);
        System.out.printf("(Kafka) Evento enviado al topic ("+topic+") para la transferencia "+clave);
        return transferenciaguardada;
    }


}
