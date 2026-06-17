package com.perfulandia.microservicio.envios.service;

import com.perfulandia.microservicio.envios.entities.Envio;
import com.perfulandia.microservicio.envios.repositories.EnvioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EnvioServiceImplTest {

    @Mock
    private EnvioRepository envioRepository;

    @InjectMocks
    private EnvioServiceImpl envioService;

    @Test
    void registrarEnvio_CuandoDatosSonValidos_DeberiaCrearConEstadoEnPreparacion() {
        Long pedidoId = 50L;
        String region = "Metropolitana";
        when(envioRepository.save(any(Envio.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Envio resultado = envioService.registrarEnvio(pedidoId, region);

        assertNotNull(resultado);
        assertEquals("En preparación", resultado.getEstadoLogistico());
        assertEquals("Metropolitana", resultado.getRegion());
        assertNotNull(resultado.getNumeroTracking());
        verify(envioRepository, times(1)).save(any(Envio.class));
    }

    @Test
    void registrarEnvio_CuandoRegionEstaVacia_DeberiaLanzarIllegalArgumentException() {
        Long pedidoId = 50L;

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            envioService.registrarEnvio(pedidoId, "   ");
        });

        assertEquals("La región de destino no puede estar vacía.", exception.getMessage());
        verify(envioRepository, never()).save(any(Envio.class));
    }

    @Test
    void actualizarEstadoLogistico_CuandoExiste_DeberiaModificarEstado() {
        Long envioId = 1L;
        Envio envioExistente = new Envio(50L, "TRK-12345", "Valparaíso", "En preparación");
        envioExistente.setId(envioId);

        when(envioRepository.findById(envioId)).thenReturn(Optional.of(envioExistente));
        when(envioRepository.save(any(Envio.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Envio resultado = envioService.actualizarEstadoLogistico(envioId, "En Ruta");

        assertNotNull(resultado);
        assertEquals("En Ruta", resultado.getEstadoLogistico());
        verify(envioRepository, times(1)).save(envioExistente);
    }

    @Test
    void obtenerEnvioPorPedido_CuandoNoExiste_DeberiaLanzarException() {
        Long pedidoIdInvalido = 999L;
        when(envioRepository.findByPedidoId(pedidoIdInvalido)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            envioService.obtenerEnvioPorPedido(pedidoIdInvalido);
        });
    }
}