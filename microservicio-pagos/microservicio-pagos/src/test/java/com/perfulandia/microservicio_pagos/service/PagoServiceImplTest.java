package com.perfulandia.microservicio_pagos.service;

import com.perfulandia.microservicio_pagos.entities.Pago;
import com.perfulandia.microservicio_pagos.repositories.PagoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PagoServiceImplTest {

    @Mock
    private PagoRepository pagoRepository;

    @InjectMocks
    private PagoServiceImpl pagoService;

    @Test
    void procesarPago_CuandoDatosSonValidos_DeberiaRegistrarComoAprobado() {
        // Arrange
        Long pedidoId = 123L;
        Double monto = 45990.0;
        String metodo = "TARJETA_CREDITO";
        
        when(pagoRepository.save(any(Pago.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Pago resultado = pagoService.procesarPago(pedidoId, monto, metodo);

        // Assert
        assertNotNull(resultado);
        assertEquals("APROBADO", resultado.getEstado());
        assertEquals(45990.0, resultado.getMonto());
        assertEquals("TARJETA_CREDITO", resultado.getMetodoPago());
        verify(pagoRepository, times(1)).save(any(Pago.class));
    }

    @Test
    void procesarPago_CuandoMontoEsInvalido_DeberiaLanzarIllegalArgumentException() {
        // Arrange
        Long pedidoId = 123L;
        Double montoInvalido = -100.0;
        String metodo = "PAYPAL";

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pagoService.procesarPago(pedidoId, montoInvalido, metodo);
        });

        assertEquals("El monto a facturar debe ser estrictamente mayor a cero.", exception.getMessage());
        verify(pagoRepository, never()).save(any(Pago.class));
    }

    @Test
    void procesarPago_CuandoMetodoDePagoVacio_DeberiaLanzarIllegalArgumentException() {
        // Arrange
        Long pedidoId = 123L;
        Double monto = 15000.0;
        String metodoVacio = "   ";

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            pagoService.procesarPago(pedidoId, monto, metodoVacio);
        });

        assertEquals("El método de pago es obligatorio para procesar la transacción.", exception.getMessage());
        verify(pagoRepository, never()).save(any(Pago.class));
    }

    @Test
    void obtenerPagosPorPedido_DeberiaRetornarListaDeTransacciones() {
        // Arrange
        Long pedidoId = 55L;
        Pago pago1 = new Pago();
        pago1.setPedidoId(pedidoId);
        when(pagoRepository.findByPedidoId(pedidoId)).thenReturn(Arrays.asList(pago1));

        // Act
        List<Pago> resultado = pagoService.obtenerPagosPorPedido(pedidoId);

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(pagoRepository, times(1)).findByPedidoId(pedidoId);
    }
}