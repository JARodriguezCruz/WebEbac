package com.ebac.modulo67.controller;

import com.ebac.modulo67.dto.Telefono;
import com.ebac.modulo67.dto.Usuario;
import com.ebac.modulo67.service.UsuarioService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioService service, PasswordEncoder passwordEncoder) {
        this.service = service;
        this.passwordEncoder = passwordEncoder;
    }

    /** Lista todos los usuarios. */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", service.findAll());
        return "usuarios";
    }

    /** Muestra el formulario para crear un nuevo usuario con 2 campos de teléfono. */
    @GetMapping("/form")
    public String formularioUsuario(Model model) {
        Usuario usuario = new Usuario();
        // Pre-poblar con 2 teléfonos vacíos para que Thymeleaf pueda bindear
        usuario.addTelefono(new Telefono());
        usuario.addTelefono(new Telefono());
        model.addAttribute("usuario", usuario);
        return "formularioUsuario";
    }

    @PostMapping("/save")
    public String guardarUsuario(@ModelAttribute Usuario usuario, Model model) {

        // -- Validaciones manuales --
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()) {
            model.addAttribute("error", "Nombre obligatorio");
            return "formularioUsuario";
        }
        if (usuario.getUsername() == null || usuario.getUsername().isBlank()) {
            model.addAttribute("error", "Username obligatorio");
            return "formularioUsuario";
        }
        if (usuario.getPassword() == null || usuario.getPassword().length() < 4) {
            model.addAttribute("error", "La contraseña debe tener mínimo 4 caracteres");
            return "formularioUsuario";
        }

        // -- Limpiar teléfonos vacíos y fijar referencia al usuario --
        if (usuario.getTelefonos() != null) {
            usuario.getTelefonos().removeIf(t -> t.getNumero() == null || t.getNumero().isBlank());
            usuario.getTelefonos().forEach(t -> t.setUsuario(usuario));
        }

        // MEJORA: hashear contraseña antes de persistir
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        service.save(usuario);
        return "redirect:/usuarios";
    }
}
