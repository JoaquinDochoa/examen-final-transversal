package cl.duoc.sucursales_service;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@OpenAPIDefinition(
		info = @Info(
				title = "SUCURSALES BENJO VIDEOJUEGOS",
				description = "Descripción:" +
						"Sistema de Gestión de sucursales de benjo videojuegos",
				version = "1.0.1",
				contact = @Contact(
						name =
								"Documentacion hecha por Benjamín Zuñiga"
						,
						email = "benj.zunigam@duocuc.cl"
				)
		)
)
@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class SucursalesServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SucursalesServiceApplication.class, args);
	}
}
