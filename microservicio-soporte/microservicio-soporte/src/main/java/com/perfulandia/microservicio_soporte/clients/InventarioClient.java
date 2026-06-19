package com.perfulandia.microservicio_soporte.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Acoplamos el cliente al nombre del microservicio de inventario registrado en Eureka
@FeignClient(name = "microservicio-stock") 
public interface InventarioClient {

    /**
     * Consume el endpoint remoto para incrementar el stock físico de un perfume tras una devolución.
     * Requisito estricto para dar cumplimiento a la HU-26.
     */
    @PutMapping("/api/stock/reingreso/{perfumeId}")
    void reingresarStockFisico(@PathVariable("perfumeId") Long perfumeId, @RequestParam("cantidad") int cantidad);
}