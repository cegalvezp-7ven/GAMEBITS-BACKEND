package com.example.back_end.config;

import com.example.back_end.model.Usuario;
import com.example.back_end.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdminUser(UsuarioRepository usuarioRepository) {
        return args -> {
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
        };
    }
}