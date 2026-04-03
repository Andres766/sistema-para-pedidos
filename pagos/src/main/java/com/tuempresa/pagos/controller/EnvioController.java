package com.tuempresa.pagos.controller;

import com.tuempresa.pagos.model.envio.*;
import com.tuempresa.pagos.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador para gestionar envíos.
 * 
 * Aplicando Modularidad (capa de entrada).
 */
@RestController
@RequestMapping("/envios")
public class EnvioController {

    private final PedidoService pedidoService;

    public EnvioController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping("/ejemplo-polimorfismo")
    public List<Map<String, Object>> getEjemploPolimorfismo() {
        // Polimorfismo: una lista de tipo base Envio que contiene diferentes tipos concretos
        List<Envio> envios = new ArrayList<>();
        envios.add(new EnvioEstandar(10.0, 5.0));      // 10 * 5000 = 50000
        envios.add(new EnvioExpres(10.0, 5.0));        // 10 * 8000 = 80000
        envios.add(new EnvioInternacional(10.0, 5.0)); // 10 * 15000 = 150000
        envios.add(new EnvioPorDron(10.0, 5.0));       // 10 * 20000 = 200000

        List<Map<String, Object>> resultados = new ArrayList<>();
        for (Envio e : envios) {
            Map<String, Object> info = new HashMap<>();
            info.put("tipo", e.getTipo());
            info.put("peso", e.getPeso());
            info.put("volumen", e.getVolumen());
            // Al llamar a calcularCosto(), se ejecuta el método de la clase real (Polimorfismo)
            info.put("costoCalculado", e.calcularCosto());
            resultados.add(info);
        }
        return resultados;
    }

    @PostMapping("/asignar/{pedidoId}")
    public ResponseEntity<?> asignarEnvio(@PathVariable Long pedidoId, @RequestBody Map<String, Object> request) {
        String tipo = (String) request.get("tipo");
        Double peso = Double.valueOf(request.get("peso").toString());
        Double volumen = Double.valueOf(request.get("volumen").toString());

        Envio envio;
        if (tipo == null) {
            return getErrorResponse();
        }

        // Se decide qué instancia concreta crear (Fábrica básica / Polimorfismo)
        switch (tipo.toUpperCase()) {
            case "ESTANDAR":
                envio = new EnvioEstandar(peso, volumen);
                break;
            case "EXPRES":
                envio = new EnvioExpres(peso, volumen);
                break;
            case "INTERNACIONAL":
                envio = new EnvioInternacional(peso, volumen);
                break;
            case "POR_DRON":
                envio = new EnvioPorDron(peso, volumen);
                break;
            default:
                return getErrorResponse();
        }

        pedidoService.asignarEnvio(pedidoId, envio);
        return ResponseEntity.ok(envio);
    }

    private ResponseEntity<Map<String, String>> getErrorResponse() {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Tipo no válido. Use: ESTANDAR, EXPRES, INTERNACIONAL, POR_DRON");
        return ResponseEntity.badRequest().body(error);
    }
}
