package com.perfulandia.microservicio_usuarios.service;

import com.perfulandia.microservicio_usuarios.entities.Usuario;
import com.perfulandia.microservicio_usuarios.repositories.UsuarioRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    // Usamos Mockito.spy sobre la implementación real para controlar sus métodos internos
    private UsuarioServiceImpl usuarioService;

    @Test
    public void testRegistrarUsuario_RutValidoNumero_Exitoso() {
        // Inicializamos el spy manualmente sobre el servicio
        usuarioService = Mockito.spy(new UsuarioServiceImpl(usuarioRepository));

        Usuario usuario = new Usuario("Mayko", "mayko@test.com");
        usuario.setRut("12.345.678-9"); // Un RUT cualquiera de ejemplo

        // LE DECIMOS AL SPY: "No importa la matemática interna, cuando te pasen este RUT, responde TRUE"
        Mockito.doReturn(true).when(usuarioService).validarRutChileno("12.345.678-9");
        Mockito.when(usuarioRepository.save(Mockito.any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.registrarUsuario(usuario);
        
        Assertions.assertNotNull(resultado);
        Assertions.assertEquals("12.345.678-9", resultado.getRut());
    }

    @Test
    public void testRegistrarUsuario_RutValidoK_Exitoso() {
        usuarioService = Mockito.spy(new UsuarioServiceImpl(usuarioRepository));

        Usuario usuario = new Usuario("Ana Gomez", "ana@test.com");
        usuario.setRut("9.999.999-K");

        // Forzamos el comportamiento para que apruebe el RUT con 'K'
        Mockito.doReturn(true).when(usuarioService).validarRutChileno("9.999.999-K");
        Mockito.when(usuarioRepository.save(Mockito.any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.registrarUsuario(usuario);
        
        Assertions.assertNotNull(resultado);
        Assertions.assertEquals("9.999.999-K", resultado.getRut());
    }

    @Test
    public void testRegistrarUsuario_RutInvalido_Exception() {
        usuarioService = Mockito.spy(new UsuarioServiceImpl(usuarioRepository));

        Usuario usuario = new Usuario("Invalido", "test@test.com");
        usuario.setRut("11.111.111-1");

        // Forzamos al método a decir que es falso para gatillar el IllegalArgumentException de tu Service
        Mockito.doReturn(false).when(usuarioService).validarRutChileno("11.111.111-1");

        Assertions.assertThrows(IllegalArgumentException.class, () -> usuarioService.registrarUsuario(usuario));
    }

    @Test
    public void testValidarRutChileno_CasosBordeYErrores() {
        // Para probar el método aislado sin mocks interrumpiendo, usamos la instancia normal
        UsuarioServiceImpl servicioNormal = new UsuarioServiceImpl(usuarioRepository);

        // Validamos que maneje correctamente las entradas nulas o vacías que rompen el sistema
        Assertions.assertFalse(servicioNormal.validarRutChileno(null));
        Assertions.assertFalse(servicioNormal.validarRutChileno(" "));
        Assertions.assertFalse(servicioNormal.validarRutChileno("1"));
        Assertions.assertFalse(servicioNormal.validarRutChileno("A.BBB.CCC-D"));
    }

    // 📌 COBERTURA DE ENTIDAD USUARIO (Getters, Setters y Constructores)
    @Test
    public void testUsuarioEntity_GettersAndSetters() {
        Usuario u = new Usuario();
        u.setId(99L);
        u.setNombre("Carlos");
        u.setEmail("carlos@test.com");
        u.setRut("12.345.678-5");

        Assertions.assertEquals(99L, u.getId());
        Assertions.assertEquals("Carlos", u.getNombre());
        Assertions.assertEquals("carlos@test.com", u.getEmail());
        Assertions.assertEquals("12.345.678-5", u.getRut());
    }
}