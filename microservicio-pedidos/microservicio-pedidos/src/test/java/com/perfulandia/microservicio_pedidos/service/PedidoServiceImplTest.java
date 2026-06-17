package com.perfulandia.microservicio_pedidos.service;

import com.perfulandia.microservicio_pedidos.entities.Pedido;
import com.perfulandia.microservicio_pedidos.repositories.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PedidoServiceImplTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @InjectMocks
    private PedidoServiceImpl pedidoService;

    @Test
    void crearPedido_CuandoDatosSonValidos_DeberiaRegistrarComoPendiente() {
        Long usuarioId = 10L;
        Double total = 59990.0;
        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Pedido resultado = pedidoService.crearPedido(usuarioId, total);

        assertNotNull(resultado);
        assertEquals("PENDIENTE", resultado.getEstado());
        assertEquals(59990.0, resultado.getTotal());
        assertNotNull(resultado.getFecha());
        verify(pedidoRepository, times(1)).save(any(Pedido.class));
    }

    @Test
    void cancelarPedidoPorInactividad_DeberiaCambiarEstadoACancelado() {
        Long pedidoId = 1L;
        Pedido pedidoExistente = new Pedido(10L, "PENDIENTE", 25000.0);
        pedidoExistente.setId(pedidoId);
        
        when(pedidoRepository.findById(pedidoId)).thenReturn(Optional.of(pedidoExistente));
        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Pedido resultado = pedidoService.cancelarPedidoPorInactividad(pedidoId);

        assertNotNull(resultado);
        assertEquals("CANCELADO", resultado.getEstado());
        verify(pedidoRepository, times(1)).save(pedidoExistente);
    }

    @Test
    void actualizarEstado_CuandoPagoEsAprobado_DeberiaCambiarAPagado() {
        Long pedidoId = 2L;
        Pedido pedidoExistente = new Pedido(10L, "PENDIENTE", 30000.0);
        pedidoExistente.setId(pedidoId);

        when(pedidoRepository.findById(pedidoId)).thenReturn(Optional.of(pedidoExistente));
        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Pedido resultado = pedidoService.actualizarEstado(pedidoId, "PAGADO");

        assertNotNull(resultado);
        assertEquals("PAGADO", resultado.getEstado());
    }

    @Test
    void crearPedido_CuandoMontoEsMenorOIgualACero_DeberiaLanzarIllegalArgumentException() {
        Long usuarioId = 10L;
        Double totalInvalido = 0.0;

        Exception excepcion = assertThrows(IllegalArgumentException.class, () -> {
            pedidoService.crearPedido(usuarioId, totalInvalido);
        });

        assertEquals("El monto total del pedido debe ser mayor a cero.", excepcion.getMessage());
        verify(pedidoRepository, never()).save(any(Pedido.class));
    }
}