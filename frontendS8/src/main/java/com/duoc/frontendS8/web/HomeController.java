package com.duoc.frontendS8.web;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;

import com.duoc.frontendS8.dto.AnimalDto;
import com.duoc.frontendS8.service.BackendApiClient;

@Controller
public class HomeController {

	private final BackendApiClient backendApiClient;

	public HomeController(BackendApiClient backendApiClient) {
		this.backendApiClient = backendApiClient;
	}

	@GetMapping("/")
	public String index(
			@RequestParam(required = false) String especie,
			@RequestParam(required = false) String raza,
			@RequestParam(required = false) String ubicacion,
			@RequestParam(required = false) Integer edadMin,
			@RequestParam(required = false) Integer edadMax,
			@RequestParam(required = false) String genero,
			@RequestParam(required = false) String estadoAdopcion,
			Model model) {
		try {
			List<AnimalDto> animales = backendApiClient.listarAnimales(
					especie, raza, ubicacion, edadMin, edadMax, genero, estadoAdopcion);
			model.addAttribute("animales", animales);
			model.addAttribute("filtroEspecie", especie);
			model.addAttribute("filtroRaza", raza);
			model.addAttribute("filtroUbicacion", ubicacion);
			model.addAttribute("filtroEdadMin", edadMin);
			model.addAttribute("filtroEdadMax", edadMax);
			model.addAttribute("filtroGenero", genero);
			model.addAttribute("filtroEstadoAdopcion", estadoAdopcion);
		}
		catch (RestClientException e) {
			model.addAttribute("animales", List.<AnimalDto>of());
			model.addAttribute(
					"backendError",
					"No se pudo conectar con el API. Asegúrese de que el backend esté en ejecución (puerto 8080) y MySQL disponible.");
		}
		return "index";
	}
}
