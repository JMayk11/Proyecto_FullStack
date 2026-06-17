package com.perfulandia.microservicio_usuarios.controllers;

import com.perfulandia.microservicio_usuarios.entities.Usuario;
import com.perfulandia.microservicio_usuarios.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/lista")
    public List<Usuario> listarUsuarios() {
        // Esto traerá los usuarios del import.sql (Mayko y Ana Gomez)
        return usuarioRepository.findAll();
    }
}