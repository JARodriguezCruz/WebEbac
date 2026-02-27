package com.ebac.modulo67.service;

import com.ebac.modulo67.dto.Telefono;
import com.ebac.modulo67.repository.TelefonoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TelefonoService {

    private final TelefonoRepository repository;

    public TelefonoService(TelefonoRepository repository) {
        this.repository = repository;
    }

    public List<Telefono> findByUsuarioId(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId);
    }
}
