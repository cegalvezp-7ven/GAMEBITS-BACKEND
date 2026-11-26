package com.example.back_end.controller;

import com.example.back_end.model.MensajeContacto;
import com.example.back_end.service.MensajeContactoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/contacto")
public class MensajeContactoController {

    private final MensajeContactoService service;

    public MensajeContactoController(MensajeContactoService service) {
        this.service = service;
    }

    @GetMapping
    public List<MensajeContacto> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public MensajeContacto enviar(@RequestBody MensajeContacto mensaje) {
        return service.guardar(mensaje);
    }
}