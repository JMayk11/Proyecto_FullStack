package com.perfulandia.microservicio_pagos.controllers;

import com.perfulandia.microservicio_pagos.entities.Pago;
import com.perfulandia.microservicio_pagos.repositories.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoRepository pagoRepository;

    // Endpoint para registrar y procesar un pago nuevo
    @PostMapping("/procesar")
    public ResponseEntity<Pago> procesarPago(@RequestBody Pago pago) {
        // Simulamos la lógica de negocio: Cualquier pago entrante se aprueba de forma automática
        pago.setEstado("APROBADO");
        
        Pago pagoGuardado = pagoRepository.save(pago);
        return ResponseEntity.ok(pagoGuardado);
    }

    // Endpoint clásico para listar todos los pagos realizados
    @GetMapping("/lista")
    public List<Pago> listarPagos() {
        return pagoRepository.findAll();
    }

    // Endpoint para consultar los pagos de un pedido específico
    @GetMapping("/pedido/{pedidoId}")
    public List<Pago> obtenerPagosPorPedido(@PathVariable Long pedidoId) {
        return pagoRepository.findByPedidoId(pedidoId);
    }
}