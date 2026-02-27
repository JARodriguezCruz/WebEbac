package com.ebac.modulo67.repository;

import com.ebac.modulo67.dto.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /** Busca un usuario por su nombre de usuario (para el login). */
    Optional<Usuario> findByUsername(String username);
}
