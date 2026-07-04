package cl.duoc.videojuegos_service;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@OpenAPIDefinition(
		info = @Info(
				title = "SERVICIO DE VIDEOJUEGOS",
		description = "Descripcion:" +
				"Servicio para CRUD de Arriendo de Videojuegos ",
		version = "1.0.1",
		contact = @Contact(
				name =
				"Documentacíon hecha por Joaquín Ochoa"
		,
		email = "joa.ochoa@duocuc.cl"
		)
		)
)

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class VideojuegosServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(VideojuegosServiceApplication.class, args);
	}
}