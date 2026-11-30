package com.example.back_end.config;

import com.example.back_end.model.Producto;
import com.example.back_end.model.Usuario;
import com.example.back_end.repository.ProductoRepository;
import com.example.back_end.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepository, ProductoRepository productoRepository) {
        return args -> {
            // 1. Inicialización del Usuario Administrador
            String adminEmail = "admin@gamebites.cl";

            if (usuarioRepository.findByEmail(adminEmail).isEmpty()) {
                Usuario admin = new Usuario();
                admin.setNombre("Administrador");
                admin.setEmail(adminEmail);
                admin.setPassword("admin123");
                admin.setRol("admin");

                usuarioRepository.save(admin);
                System.out.println(">>> Usuario Administrador creado en la base de datos.");
            }

            // 2. catalogo de productos
            List<Producto> catalogoInicial = List.of(
                crearProducto("Box Cyberpunk", "Edición especial inspirada en Night City con chocolates artesanales.", 29990.0, 15, "/images/box-cyberpunk.jpg", "Cajas"),
                crearProducto("Box Fortnite", "Caja temática Battle Royale con selección de chocolates gamer.", 24990.0, 20, "/images/box-fortnite.jpg", "Cajas"),
                crearProducto("Box GTA", "Edición coleccionista Los Santos con bombones surtidos.", 27990.0, 12, "/images/box-gta.jpg", "Cajas"),
                crearProducto("Box Minecraft", "Caja cúbica de chocolates artesanales estilo bloques.", 22990.0, 25, "/images/box-minecraft.jpg", "Cajas"),
                crearProducto("Box Nintendo", "Selección clásica retro con chocolates premium.", 34990.0, 10, "/images/box-nintendo.jpg", "Cajas"),
                crearProducto("Box Pokemon", "Caja sorpresa entrenador con chocolates temáticos.", 26990.0, 18, "/images/box-pokemon.jpg", "Cajas"),
                crearProducto("Box Roblox", "Pack creativo de chocolates ideales para regalo.", 19990.0, 30, "/images/box-roblox.jpg", "Cajas"),
                crearProducto("Box Zelda", "Edición especial Hyrule con chocolates finos.", 32990.0, 14, "/images/box-zelda.jpg", "Cajas"),
                crearProducto("Ghost", "Figura de chocolate artesanal edición Ghost.", 14990.0, 20, "/images/ghost.jpg", "Figuras"),
                crearProducto("Hextech", "Chocolate relleno edición especial Hextech.", 18990.0, 15, "/images/hextech.jpg", "Figuras"),
                crearProducto("Kart", "Chocolate temático de carreras edición Kart.", 16990.0, 22, "/images/kart.jpg", "Figuras"),
                crearProducto("Pokeball", "Esfera de chocolate rellena estilo Pokeball.", 12990.0, 35, "/images/pokeball.jpg", "Coleccionables"),
                crearProducto("Redstone", "Bloque de chocolate energético estilo Redstone.", 13990.0, 28, "/images/redstone.jpg", "Coleccionables"),
                crearProducto("Shield", "Chocolate artesanal con diseño de escudo.", 17990.0, 16, "/images/shield.jpg", "Coleccionables"),
                crearProducto("Skull", "Chocolate oscuro edición Skull.", 15990.0, 19, "/images/skull.jpg", "Coleccionables"),
                crearProducto("Triforce", "Trío de chocolates dorados edición Triforce.", 21990.0, 14, "/images/triforce.jpg", "Coleccionables")
            );

            List<Producto> existentes = productoRepository.findAll();
            int agregados = 0;

            for (Producto nuevo : catalogoInicial) {
                boolean yaExiste = existentes.stream()
                        .anyMatch(p -> p.getNombre() != null && p.getNombre().equalsIgnoreCase(nuevo.getNombre()));

                if (!yaExiste) {
                    productoRepository.save(nuevo);
                    agregados++;
                }
            }

            if (agregados > 0) {
                System.out.println(">>> Se agregaron " + agregados + " productos nuevos a la base de datos.");
            }
        };
    }

    private Producto crearProducto(String nombre, String descripcion, Double precio, Integer stock, String imagen, String categoria) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setPrecio(precio);
        p.setStock(stock);
        p.setImagen(imagen);
        p.setCategoria(categoria);
        return p;
    }
}