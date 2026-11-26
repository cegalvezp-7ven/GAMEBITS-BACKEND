package com.example.back_end.service;

import com.example.back_end.model.Pedido;
import com.example.back_end.repository.PedidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {

    @Mock
    private PedidoRepository repository;

    @InjectMocks
    private PedidoService service;

    @Test
    void procesarPedido_DebeAsignarFechaYEstadoCompletado() {
        Pedido pedido = new Pedido();
        pedido.setClienteEmail("cliente@gamebits.com");
        pedido.setTotal(new BigDecimal("45.00"));
        pedido.setEstado(null); // Probamos que asigne el estado por defecto

        when(repository.save(any(Pedido.class))).thenAnswer(i -> i.getArguments()[0]);

        Pedido procesado = service.procesarPedido(pedido);

        assertNotNull(procesado.getFecha());
        assertEquals("COMPLETADO", procesado.getEstado());
    }
}