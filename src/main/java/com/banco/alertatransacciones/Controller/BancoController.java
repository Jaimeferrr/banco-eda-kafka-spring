package com.banco.alertatransacciones.Controller;

import com.banco.alertatransacciones.Model.Transferencia;
import com.banco.alertatransacciones.Service.BancoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/banco")
public class BancoController {

    @Autowired
    private BancoService bancoService;

    @PostMapping("/transferir")

    public ResponseEntity<Transferencia> realizarTransferencia (@RequestBody Transferencia nuevaTransferencia){
        Transferencia resultado = bancoService.procesarTransferencia(nuevaTransferencia);
        return ResponseEntity.ok(resultado);
    }

}
