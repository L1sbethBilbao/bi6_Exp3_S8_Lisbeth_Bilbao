package com.duoc.backendS8.web;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiInfoController {

	@GetMapping(value = "/", produces = MediaType.TEXT_PLAIN_VALUE + ";charset=UTF-8")
	public String raiz() {
		return """
				Backend Unidos por los Animales — API en ejecución (puerto 8080).

				Interfaz web (Thymeleaf): http://localhost:8081

				Endpoints públicos:
				  POST /api/auth/login     — body JSON { "username", "password" }
				  GET  /api/animales       — listado y filtros (sin token)
				  GET  /api/animales/{id}

				Resto de /api/** requiere JWT con roles (COORDINADOR, VETERINARIO, GESTOR).
				El login devuelve el token y la lista "roles".

				Estado: GET /actuator/health
				""";
	}
}
