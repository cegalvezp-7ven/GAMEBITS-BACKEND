package com.example.back_end.service;

import com.example.back_end.model.Usuario;
import com.example.back_end.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private UsuarioService service;

    @Test
    void registrar_CuandoEmailNoExiste_DebeGuardarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Jugador Uno");
        usuario.setEmail("player1@gamebits.com");
        usuario.setPassword("123456");

        when(repository.findByEmail("player1@gamebits.com")).thenReturn(Optional.empty());
        when(repository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = service.registrar(usuario);

        assertNotNull(resultado);
        assertEquals("player1@gamebits.com", resultado.getEmail());
    }

    @Test
    void registrar_CuandoEmailYaExiste_DebeLanzarExcepcion() {
        Usuario existente = new Usuario();
        existente.setEmail("admin@gamebits.com");

        when(repository.findByEmail("admin@gamebits.com")).thenReturn(Optional.of(existente));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            service.registrar(existente);
        });

        assertEquals("El correo ya está registrado", ex.getMessage());
        verify(repository, never()).save(any(Usuario.class));
    }

    @Test
    void autenticar_CuandoCredencialesSonCorrectas_DebeRetornarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("admin@gamebits.com");
        usuario.setPassword("secreto");

        when(repository.findByEmail("admin@gamebits.com")).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = service.autenticar("admin@gamebits.com", "secreto");

        assertTrue(resultado.isPresent());
    }

    @Test
    void autenticar_CuandoPasswordEsIncorrecta_DebeRetornarVacio() {
        Usuario usuario = new Usuario();
        usuario.setEmail("admin@gamebits.com");
        usuario.setPassword("secreto");

        when(repository.findByEmail("admin@gamebits.com")).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = service.autenticar("admin@gamebits.com", "clave_mala");

        assertTrue(resultado.isEmpty());
    }
}