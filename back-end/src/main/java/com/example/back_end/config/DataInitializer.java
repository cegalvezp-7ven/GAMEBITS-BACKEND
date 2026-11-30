package com.example.back_end.config;

import com.example.back_end.model.Producto;
import com.example.back_end.model.Usuario;
import com.example.back_end.repository.ProductoRepository;
import com.example.back_end.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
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

            // 2. Inicialización del Catálogo de Productos (sin duplicar los existentes)
            List<Producto> catalogoInicial = List.of(
                crearProducto("Box Cyberpunk", "Edición especial inspirada en Night City con chocolates artesanales.", new BigDecimal("29990"), 15, "/images/box-cyberpunk.jpg", "Cyberpunk"),
                crearProducto("Box Fortnite", "Caja temática Battle Royale con selección de chocolates gamer.", new BigDecimal("24990"), 20, "/images/box-fortnite.jpg", "Fortnite"),
                crearProducto("Box GTA", "Edición coleccionista Los Santos con bombones surtidos.", new BigDecimal("27990"), 12, "/images/box-gta.jpg", "GTA"),
                crearProducto("Box Minecraft", "Caja cúbica de chocolates artesanales estilo bloques.", new BigDecimal("22990"), 25, "/images/box-minecraft.jpg", "Minecraft"),
                crearProducto("Box Nintendo", "Selección clásica retro con chocolates premium.", new BigDecimal("34990"), 10, "/images/box-nintendo.jpg", "Nintendo"),
                crearProducto("Box Pokemon", "Caja sorpresa entrenador con chocolates temáticos.", new BigDecimal("26990"), 18, "/images/box-pokemon.jpg", "Pokemon"),
                crearProducto("Box Roblox", "Pack creativo de chocolates ideales para regalo.", new BigDecimal("19990"), 30, "/images/box-roblox.jpg", "Roblox"),
                crearProducto("Box Zelda", "Edición especial Hyrule con chocolates finos.", new BigDecimal("32990"), 14, "/images/box-zelda.jpg", "Zelda"),
                crearProducto("Ghost", "Figura de chocolate artesanal edición Ghost.", new BigDecimal("14990"), 20, "/images/ghost.jpg", "Call of Duty"),
                crearProducto("Hextech", "Chocolate relleno edición especial Hextech.", new BigDecimal("18990"), 15, "/images/hextech.jpg", "League of Legends"),
                crearProducto("Kart", "Chocolate temático de carreras edición Kart.", new BigDecimal("16990"), 22, "/images/kart.jpg", "Mario Kart"),
                crearProducto("Pokeball", "Esfera de chocolate rellena estilo Pokeball.", new BigDecimal("12990"), 35, "/images/pokeball.jpg", "Pokemon"),
                crearProducto("Redstone", "Bloque de chocolate energético estilo Redstone.", new BigDecimal("13990"), 28, "/images/redstone.jpg", "Minecraft"),
                crearProducto("Shield", "Chocolate artesanal con diseño de escudo.", new BigDecimal("17990"), 16, "/images/shield.jpg", "Zelda"),
                crearProducto("Skull", "Chocolate oscuro edición Skull.", new BigDecimal("15990"), 19, "/images/skull.jpg", "Halo"),
                crearProducto("Triforce", "Trío de chocolates dorados edición Triforce.", new BigDecimal("21990"), 14, "/images/triforce.jpg", "Zelda")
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

    private Producto crearProducto(String nombre, String descripcion, BigDecimal precio, Integer stock, String imagenUrl, String franquicia) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setPrecio(precio);
        p.setStock(stock);
        p.setImagenUrl(imagenUrl);
        p.setFranquicia(franquicia);
        return p;
    }
}