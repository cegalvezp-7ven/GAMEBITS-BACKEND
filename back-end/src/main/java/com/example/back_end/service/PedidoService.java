package com.example.back_end.service;

import com.example.back_end.model.Pedido;
import com.example.back_end.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    public Pedido procesarPedido(Pedido pedido) {
        pedido.setFecha(LocalDateTime.now());
        if (pedido.getEstado() == null || pedido.getEstado().isEmpty()) {
            pedido.setEstado("COMPLETADO");
        }
        return repository.save(pedido);
    }
}
