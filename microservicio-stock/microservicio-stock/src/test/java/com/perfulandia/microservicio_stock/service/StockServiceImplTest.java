package com.perfulandia.microservicio_stock.service;

import com.perfulandia.microservicio_stock.entities.Stock;
import com.perfulandia.microservicio_stock.repositories.StockRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StockServiceImplTest {

    @Mock
    private StockRepository stockRepository;

    @InjectMocks
    private StockServiceImpl stockService;

    @Test
    void obtenerStockPorProducto_CuandoExiste_DeberiaRetornarStock() {
        Long productoId = 1L;
        Stock stockSimulado = new Stock(productoId, 20, 5);
        when(stockRepository.findByProductoId(productoId)).thenReturn(Optional.of(stockSimulado));

        Stock resultado = stockService.obtenerStockPorProducto(productoId);

        assertNotNull(resultado);
        assertEquals(20, resultado.getCantidad());
        verify(stockRepository, times(1)).findByProductoId(productoId);
    }

    @Test
    void actualizarStock_CuandoCantidadEsValida_DeberiaModificarYGuardar() {
        Long productoId = 1L;
        Stock stockExistente = new Stock(productoId, 10, 5);
        when(stockRepository.findByProductoId(productoId)).thenReturn(Optional.of(stockExistente));
        when(stockRepository.save(any(Stock.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Stock resultado = stockService.actualizarStock(productoId, 15);

        assertNotNull(resultado);
        assertEquals(15, resultado.getCantidad());
        verify(stockRepository, times(1)).save(stockExistente);
    }

    @Test
    void actualizarStock_CuandoCantidadEsNegativa_DeberiaLanzarException() {
        Long productoId = 1L;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            stockService.actualizarStock(productoId, -5);
        });

        assertEquals("La cantidad de stock no puede ser negativa.", exception.getMessage());
        verify(stockRepository, never()).save(any(Stock.class));
    }
}