package com.example.back_end.service;

import com.example.back_end.model.Producto;
import com.example.back_end.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Producto actualizar(Long id, Producto detalles) {
        return repository.findById(id).map(p -> {
            p.setNombre(detalles.getNombre());
            p.setDescripcion(detalles.getDescripcion());
            p.setPrecio(detalles.getPrecio());
            p.setStock(detalles.getStock());
            p.setImagenUrl(detalles.getImagenUrl());
            p.setFranquicia(detalles.getFranquicia());
            return repository.save(p);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
