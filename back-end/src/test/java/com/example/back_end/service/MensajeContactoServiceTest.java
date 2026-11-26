package com.example.back_end.service;

import com.example.back_end.model.MensajeContacto;
import com.example.back_end.repository.MensajeContactoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MensajeContactoServiceTest {

    @Mock
    private MensajeContactoRepository repository;

    @InjectMocks
    private MensajeContactoService service;

    @Test
    void guardar_DebeAsignarFechaYGuardarMensaje() {
        MensajeContacto mensaje = new MensajeContacto();
        mensaje.setNombre("Ana");
        mensaje.setEmail("ana@correo.com");
        mensaje.setMensaje("Consulta sobre envíos");

        when(repository.save(any(MensajeContacto.class))).thenAnswer(i -> i.getArguments()[0]);

        MensajeContacto guardado = service.guardar(mensaje);

        assertNotNull(guardado.getFecha());
        assertEquals("Ana", guardado.getNombre());
    }
}