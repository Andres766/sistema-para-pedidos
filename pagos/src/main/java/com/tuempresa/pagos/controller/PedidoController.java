package com.tuempresa.pagos.controller;

import com.tuempresa.pagos.model.pedido.Pedido;
import com.tuempresa.pagos.model.pedido.DetallePedido;
import com.tuempresa.pagos.model.usuario.Usuario;
import com.tuempresa.pagos.service.PedidoService;
import com.tuempresa.pagos.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador para la gestión de pedidos.
 * 
 * Aplicando Modularidad e Integración.
 */
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;
    private final UsuarioService usuarioService;

    public PedidoController(PedidoService pedidoService, UsuarioService usuarioService) {
        this.pedidoService = pedidoService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/crear")
    public ResponseEntity<String> crearPedido(@RequestParam Long id, @RequestParam Long usuarioId) {
        Optional<Usuario> usuarioOpt = usuarioService.buscarPorId(usuarioId);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Usuario no encontrado.");
        }
        Pedido pedido = new Pedido(id, usuarioOpt.get());
        pedidoService.registrarPedido(pedido);
        return ResponseEntity.ok("Pedido creado para el usuario: " + usuarioOpt.get().getNombre());
    }

    @PostMapping("/{id}/agregar-detalle")
    public ResponseEntity<String> agregarDetalle(@PathVariable Long id, @RequestBody DetallePedido detalle) {
        pedidoService.agregarDetalleAPedido(id, detalle);
        return ResponseEntity.ok("Detalle agregado al pedido.");
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoService.listarPedidos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPedido(@PathVariable Long id) {
        return pedidoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
