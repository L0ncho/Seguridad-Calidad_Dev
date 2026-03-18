package com.duoc.veterinaria;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

    // Este Bean se ejecuta justo después de que la aplicación arranca
	@Bean
	public CommandLineRunner initData(UserRepository userRepository) {
		return args -> {
            // Revisamos si la base de datos está vacía
			if (userRepository.count() == 0) {
				User admin = new User();
				admin.setUsername("admin");
				admin.setPassword("admin123");
				admin.setRol("ADMIN");
				userRepository.save(admin);

				User vet = new User();
				vet.setUsername("veterinario");
				vet.setPassword("vet123");
				vet.setRol("VET");
				userRepository.save(vet);

				User recepcionista = new User();
				recepcionista.setUsername("recepcion");
				recepcionista.setPassword("recepcion123");
				recepcionista.setRol("RECEPCIONISTA");
				userRepository.save(recepcionista);
                
                System.out.println("====== 3 USUARIOS CREADOS EXITOSAMENTE ======");
			}
		};
	}
}