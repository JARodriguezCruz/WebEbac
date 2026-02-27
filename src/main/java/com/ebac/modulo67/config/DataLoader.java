package com.ebac.modulo67.config;

import com.ebac.modulo67.dto.Telefono;
import com.ebac.modulo67.dto.Usuario;
import com.ebac.modulo67.repository.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    @Bean
    public CommandLineRunner cargarDatosIniciales(UsuarioRepository usuarioRepository,
                                                   PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.count() > 0) {
                log.info("DataLoader: la base de datos ya tiene usuarios, se omite la carga inicial.");
                return;
            }

            log.info("DataLoader: insertando usuarios de prueba...");

            // --- Usuario administrador ---
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@ebac.com");

            Telefono tel1 = new Telefono();
            tel1.setNumero("5512345678");

            Telefono tel2 = new Telefono();
            tel2.setNumero("5587654321");

            admin.addTelefono(tel1);
            admin.addTelefono(tel2);

            usuarioRepository.save(admin);

            // --- Usuario de prueba ---
            Usuario user = new Usuario();
            user.setNombre("Juan Pérez");
            user.setUsername("jperez");
            user.setPassword(passwordEncoder.encode("pass1234"));
            user.setEmail("jperez@ebac.com");

            Telefono tel3 = new Telefono();
            tel3.setNumero("5599887766");
            user.addTelefono(tel3);

            usuarioRepository.save(user);

            log.info("DataLoader: usuarios creados exitosamente.");
            log.info("  → admin   / admin123");
            log.info("  → jperez  / pass1234");
        };
    }
}
