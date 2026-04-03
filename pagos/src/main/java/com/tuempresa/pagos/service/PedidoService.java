package com.tuempresa.pagos.service;

import com.tuempresa.pagos.model.pedido.Pedido;
import com.tuempresa.pagos.model.pedido.DetallePedido;
import com.tuempresa.pagos.model.envio.Envio;
import com.tuempresa.pagos.model.transaccion.Pago;
import com.tuempresa.pagos.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio para gestionar pedidos.
 * 
 * Aplicando Modularidad e Integración.
 */
@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public void registrarPedido(Pedido pedido) {
        pedidoRepository.save(pedido);
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    public void agregarDetalleAPedido(Long pedidoId, DetallePedido detalle) {
        buscarPorId(pedidoId).ifPresent(p -> {
            p.agregarDetalle(detalle);
            pedidoRepository.save(p);
        });
    }

    public void asignarEnvio(Long pedidoId, Envio envio) {
        buscarPorId(pedidoId).ifPresent(p -> {
            p.setEnvio(envio);
            pedidoRepository.save(p);
        });
    }

    public void procesarPago(Long pedidoId, Pago pago) {
        buscarPorId(pedidoId).ifPresent(p -> {
            // pago.procesarPago(); // El pago ya fue procesado por el PagoService
            p.setPago(pago);
            p.setEstado("PAGADO");
            pedidoRepository.save(p);
        });
    }
}
