package com.example.back_end.service;

import com.example.back_end.model.Producto;
import com.example.back_end.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository repository;

    @InjectMocks
    private ProductoService service;

    @Test
    void listarTodos_DebeRetornarListaDeProductos() {
        // 1. Preparar datos simulados
        Producto p1 = new Producto();
        p1.setNombre("Chocolate Zelda");
        p1.setPrecio(new BigDecimal("15.99"));

        when(repository.findAll()).thenReturn(List.of(p1));

        // 2. Ejecutar el método a probar
        List<Producto> resultado = service.listarTodos();

        // 3. Verificar resultados
        assertEquals(1, resultado.size());
        assertEquals("Chocolate Zelda", resultado.get(0).getNombre());
        verify(repository, times(1)).findAll();
    }

    @Test
    void obtenerPorId_CuandoExiste_DebeRetornarProducto() {
        Producto p1 = new Producto();
        p1.setId(1L);
        p1.setNombre("Box Minecraft");

        when(repository.findById(1L)).thenReturn(Optional.of(p1));

        Optional<Producto> resultado = service.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Box Minecraft", resultado.get().getNombre());
    }

    @Test
    void guardar_DebeRetornarProductoGuardado() {
        Producto nuevo = new Producto();
        nuevo.setNombre("Box Cyberpunk");

        when(repository.save(any(Producto.class))).thenReturn(nuevo);

        Producto guardado = service.guardar(nuevo);

        assertNotNull(guardado);
        assertEquals("Box Cyberpunk", guardado.getNombre());
    }
}