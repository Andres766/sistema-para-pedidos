package com.tuempresa.pagos.controller;

import com.tuempresa.pagos.model.transaccion.Pago;
import com.tuempresa.pagos.model.transaccion.Reembolso;
import com.tuempresa.pagos.model.transaccion.Transaccion;
import com.tuempresa.pagos.service.PagoService;
import com.tuempresa.pagos.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para la gestión de pagos y transacciones.
 * 
 * Aplicando Modularidad (capa de entrada).
 */
@RestController
@RequestMapping("/pagos")
public class PagoController {

    private final PagoService pagoService;
    private final PedidoService pedidoService;

    public PagoController(PagoService pagoService, PedidoService pedidoService) {
        this.pagoService = pagoService;
        this.pedidoService = pedidoService;
    }

    /**
     * Endpoint requerido por el taller: POST /pagos
     */
    @PostMapping
    public ResponseEntity<String> registrarPagoDirecto(@RequestParam Long id,
                                                        @RequestParam double monto,
                                                        @RequestParam String pedidoAsociado) {
        Pago pago = new Pago(id, monto, pedidoAsociado);
        pagoService.registrarPago(pago);
        return ResponseEntity.ok("Pago registrado correctamente.");
    }

    @PostMapping("/registrar/{pedidoId}")
    public ResponseEntity<String> registrarPagoConPedido(@PathVariable Long pedidoId,
                                                          @RequestParam Long id,
                                                          @RequestParam double monto,
                                                          @RequestParam String pedidoAsociado) {
        Pago pago = new Pago(id, monto, pedidoAsociado);
        pagoService.registrarPago(pago);
        pedidoService.procesarPago(pedidoId, pago);
        return ResponseEntity.ok("Pago registrado y asociado al pedido correctamente.");
    }

    @PostMapping("/reembolsar/{pedidoId}")
    public ResponseEntity<String> reembolsar(@PathVariable Long pedidoId,
                                              @RequestParam Long id,
                                              @RequestParam double monto,
                                              @RequestParam String motivo) {
        Reembolso reembolso = new Reembolso(id, monto, motivo);
        pagoService.registrarTransaccion(reembolso);
        // El pedido solo soporta Pago en su campo pago para simplificar el taller
        return ResponseEntity.ok("Reembolso registrado y procesado correctamente.");
    }

    /**
     * Endpoint requerido por el taller: GET /pagos
     */
    @GetMapping
    public List<Pago> listarPagos() {
        return pagoService.listarPagos();
    }

    @GetMapping("/transacciones")
    public List<Transaccion> listarTransacciones() {
        return pagoService.listarTransacciones();
    }
}