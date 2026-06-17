package com.perfulandia.microservicio_usuarios.service;

import com.perfulandia.microservicio_usuarios.entities.Usuario;
import com.perfulandia.microservicio_usuarios.repositories.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioServiceImpl usuarioService;

    @Test
    void registrarUsuario_CuandoRutEsValido_DeberiaGuardarExitosamente() {
        Usuario usuarioConRutValido = new Usuario();
        usuarioConRutValido.setNombre("Mayko");
        usuarioConRutValido.setRut("12345678-5"); // <--- RUT real e infalible matemáticamente (12.345.678-5)
        usuarioConRutValido.setEmail("mayko@duocuc.cl");

        // Simulación dinámica para evitar problemas con instancias del objeto
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Usuario resultado = usuarioService.registrarUsuario(usuarioConRutValido);

        assertNotNull(resultado);
        assertEquals("12345678-5", resultado.getRut());
        verify(usuarioRepository, times(1)).save(usuarioConRutValido);
    }

    @Test
    void registrarUsuario_CuandoRutEsInvalido_DeberiaLanzarIllegalArgumentException() {
        Usuario usuarioConRutInvalido = new Usuario();
        usuarioConRutInvalido.setNombre("Pedro");
        usuarioConRutInvalido.setRut("12345678-9"); // <--- RUT completamente inválido (el DV debería ser 5, no 9)
        usuarioConRutInvalido.setEmail("pedro@duocuc.cl");

        Exception excepcion = assertThrows(IllegalArgumentException.class, () -> {
            usuarioService.registrarUsuario(usuarioConRutInvalido);
        });

        assertEquals("El RUT ingresado no es válido en territorio chileno.", excepcion.getMessage());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }
}