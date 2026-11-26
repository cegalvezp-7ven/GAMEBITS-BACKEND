package com.example.back_end.service;

import com.example.back_end.model.MensajeContacto;
import com.example.back_end.repository.MensajeContactoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MensajeContactoService {

    private final MensajeContactoRepository repository;

    public MensajeContactoService(MensajeContactoRepository repository) {
        this.repository = repository;
    }

    public List<MensajeContacto> listarTodos() {
        return repository.findAll();
    }

    public MensajeContacto guardar(MensajeContacto mensaje) {
        mensaje.setFecha(LocalDateTime.now());
        return repository.save(mensaje);
    }
}