package com.perfulandia.microservicio_usuarios.controllers;

import com.perfulandia.microservicio_usuarios.entities.Usuario;
import com.perfulandia.microservicio_usuarios.repositories.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UsuarioController.class)
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioRepository usuarioRepository;

    @Test
    public void testListarUsuarios_Exitoso() throws Exception {
        Usuario u1 = new Usuario("Mayko", "mayko@test.com");
        u1.setRut("19.234.567-8");
        Usuario u2 = new Usuario("Ana Gomez", "ana@test.com");
        u2.setRut("18.345.678-K");

        List<Usuario> listaMock = Arrays.asList(u1, u2);
        Mockito.when(usuarioRepository.findAll()).thenReturn(listaMock);

        mockMvc.perform(get("/usuarios/lista")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Mayko"))
                .andExpect(jsonPath("$[1].nombre").value("Ana Gomez"));
    }
}