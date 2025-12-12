package com.sena.recolecciondatos.controller;

import com.sena.recolecciondatos.model.Usuario;
import com.sena.recolecciondatos.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UsuarioController {

    @Autowired
    UsuarioRepository repo;

    @GetMapping("/")
    public String inicio() { return "index"; }

    @GetMapping("/formulario")
    public String formulario() { return "formulario"; }

    @PostMapping("/registrar")
    public String registrar(@RequestParam String nombre,
                            @RequestParam String correo,
                            @RequestParam int edad) {
        Usuario u = new Usuario(nombre, correo, edad);
        repo.guardar(u);
        return "redirect:/listado";
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("usuarios", repo.listar());
        return "listado";
    }
}
