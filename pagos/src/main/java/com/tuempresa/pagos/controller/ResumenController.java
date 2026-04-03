package com.tuempresa.pagos.controller;

import com.tuempresa.pagos.service.PedidoService;
import com.tuempresa.pagos.service.UsuarioService;
import com.tuempresa.pagos.service.PagoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador para reportes y resúmenes del sistema.
 * 
 * Aplicando Modularidad.
 */
@RestController
@RequestMapping("/resumen")
public class ResumenController {

    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;
    private final PagoService pagoService;

    public ResumenController(PedidoService pedidoService, UsuarioService usuarioService, PagoService pagoService) {
        this.pedidoService = pedidoService;
        this.usuarioService = usuarioService;
        this.pagoService = pagoService;
    }

    @GetMapping
    public Map<String, Object> getResumen() {
        Map<String, Object> resumen = new HashMap<>();
        resumen.put("totalUsuarios", usuarioService.listarUsuarios().size());
        resumen.put("totalPedidos", pedidoService.listarPedidos().size());
        resumen.put("totalTransacciones", pagoService.listarTransacciones().size());
        
        double totalRecaudado = pagoService.listarTransacciones().stream()
                .filter(t -> t.getEstado().equals("PROCESADO"))
                .mapToDouble(t -> t.getMonto())
                .sum();
        
        resumen.put("totalRecaudado", totalRecaudado);
        return resumen;
    }
}
