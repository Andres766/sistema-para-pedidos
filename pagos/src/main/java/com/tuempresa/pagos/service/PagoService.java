package com.tuempresa.pagos.service;

import com.tuempresa.pagos.model.transaccion.Pago;
import com.tuempresa.pagos.model.transaccion.Reembolso;
import com.tuempresa.pagos.model.transaccion.Transaccion;
import com.tuempresa.pagos.repository.PagoRepository;
import com.tuempresa.pagos.repository.ReembolsoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio para gestionar transacciones de pago.
 * 
 * Aplicando Modularidad (capa de lógica).
 */
@Service
public class PagoService {

    private final PagoRepository pagoRepository;
    private final ReembolsoRepository reembolsoRepository;

    public PagoService(PagoRepository pagoRepository, ReembolsoRepository reembolsoRepository) {
        this.pagoRepository = pagoRepository;
        this.reembolsoRepository = reembolsoRepository;
    }

    /**
     * Registra una transacción en el sistema.
     */
    public void registrarTransaccion(Transaccion t) {
        t.procesar();
        if (t instanceof Pago) {
            pagoRepository.save((Pago) t);
        } else if (t instanceof Reembolso) {
            reembolsoRepository.save((Reembolso) t);
        }
    }

    /**
     * Registra un pago en el sistema.
     * 
     * Requerimiento del taller: método público registrarPago(Pago p).
     */
    public void registrarPago(Pago p) {
        p.procesarPago(); // Usando el método requerido por el taller
        pagoRepository.save(p);
    }

    /**
     * Retorna una lista de todos los pagos.
     * 
     * Requerimiento del taller: método público listarPagos().
     */
    public List<Pago> listarPagos() {
        return pagoRepository.findAll();
    }

    /**
     * Retorna una lista de todas las transacciones.
     */
    public List<Transaccion> listarTransacciones() {
        List<Transaccion> transacciones = new ArrayList<>();
        transacciones.addAll(pagoRepository.findAll());
        transacciones.addAll(reembolsoRepository.findAll());
        return transacciones;
    }

    // Default (package-private): solo accesible dentro del mismo paquete
    // Requerimiento del taller: método interno para buscar pagos por id
    Pago buscarPagoPorId(Long id) {
        return pagoRepository.findById(id).orElse(null);
    }

    // Default (package-private): para buscar cualquier transacción
    Transaccion buscarPorId(Long id) {
        Pago p = pagoRepository.findById(id).orElse(null);
        if (p != null) return p;
        return reembolsoRepository.findById(id).orElse(null);
    }
}
