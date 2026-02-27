package com.ebac.modulo67.service;

import com.ebac.modulo67.dto.Usuario;
import com.ebac.modulo67.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    public LoginService(UsuarioRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    //Valida credenciales buscando el usuario por username

    public boolean validarLogin(String username, String password) {
        Optional<Usuario> userOpt = repository.findByUsername(username);
        if (userOpt.isEmpty()) return false;
        return encoder.matches(password, userOpt.get().getPassword());
    }
}
