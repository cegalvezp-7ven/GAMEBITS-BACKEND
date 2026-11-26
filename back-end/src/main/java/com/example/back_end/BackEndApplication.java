package com.example.back_end;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.back_end.model.Producto;
import com.example.back_end.repository.ProductoRepository;

@SpringBootApplication
public class BackEndApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackEndApplication.class, args);
	}
	
	@Bean
    CommandLineRunner iniciarBaseDeDatos(ProductoRepository repository) {
        return args -> {
            // Producto 1: Zelda
            Producto p1 = new Producto();
            p1.setNombre("Caja Trifuerza");
            p1.setDescripcion("Surtido de chocolates dorados con relleno de avellana.");
            p1.setPrecio(new BigDecimal("15.99"));
            p1.setStock(50);
            p1.setImagenUrl("/images/box-zelda.jpg");
            p1.setFranquicia("Zelda");

            // Producto 2: Minecraft
            Producto p2 = new Producto();
            p2.setNombre("Bloque de Redstone");
            p2.setDescripcion("Chocolate negro crujiente con centro de fresa picante.");
            p2.setPrecio(new BigDecimal("12.50"));
            p2.setStock(100);
            p2.setImagenUrl("/images/box-minecraft.jpg");
            p2.setFranquicia("Minecraft");

            // Producto 3: Cyberpunk
            Producto p3 = new Producto();
            p3.setNombre("Chip de Neón");
            p3.setDescripcion("Barra de chocolate blanco con popping candy fluorescente.");
            p3.setPrecio(new BigDecimal("18.00"));
            p3.setStock(30);
            p3.setImagenUrl("/images/box-cyberpunk.jpg");
            p3.setFranquicia("Cyberpunk");

            // Guardar en la base de datos (si la tabla está vacía para no duplicar)
            if (repository.count() == 0) {
                repository.save(p1);
                repository.save(p2);
                repository.save(p3);
                System.out.println("¡Productos de prueba guardados en Neon!");
            }
        };
    }
}
