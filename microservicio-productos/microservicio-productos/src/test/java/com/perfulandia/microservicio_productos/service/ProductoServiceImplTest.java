package com.perfulandia.microservicio_productos.service;

import com.perfulandia.microservicio_productos.entities.Producto;
import com.perfulandia.microservicio_productos.repositories.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductoServiceImplTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoServiceImpl productoService;

    // =========================================================================
    // TEST 1: HU-01 / HU-02 - Listar catálogo completo exitosamente
    // =========================================================================
    @Test
    void obtenerTodosLosProductos_DeberiaRetornarListaCompleta() {
        // Arrange
        Producto p1 = new Producto(); // Asumiendo setters estándar, ajustamos si es necesario
        Producto p2 = new Producto();
        when(productoRepository.findAll()).thenReturn(Arrays.asList(p1, p2));

        // Act
        List<Producto> resultado = productoService.obtenerTodosLosProductos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(productoRepository, times(1)).findAll();
    }

    // =========================================================================
    // TEST 2: HU-03 - Obtener detalle de producto por ID válido
    // =========================================================================
    @Test
    void obtenerProductoPorId_CuandoExiste_DeberiaRetornarProducto() {
        // Arrange
        Long productoId = 1L;
        Producto productoFalso = new Producto();
        // Supongamos que tiene setId, si da error usaremos su constructor
        when(productoRepository.findById(productoId)).thenReturn(Optional.of(productoFalso));

        // Act
        Producto resultado = productoService.obtenerProductoPorId(productoId);

        // Assert
        assertNotNull(resultado);
        verify(productoRepository, times(1)).findById(productoId);
    }

    // =========================================================================
    // TEST 3: Prueba Influyente - Lanzar excepción si el Producto NO existe
    // =========================================================================
    @Test
    void obtenerProductoPorId_CuandoNoExiste_DeberiaLanzarIllegalArgumentException() {
        // Arrange
        Long idInexistente = 99L;
        when(productoRepository.findById(idInexistente)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            productoService.obtenerProductoPorId(idInexistente);
        });

        assertTrue(exception.getMessage().contains("no existe en el catálogo"));
    }
}