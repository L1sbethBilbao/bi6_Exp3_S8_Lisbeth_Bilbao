package com.duoc.frontendS8.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record AnimalForm(
		@NotBlank(message = "El nombre es obligatorio") String nombre,
		String especie,
		String raza,
		@Min(value = 0, message = "La edad no puede ser negativa") Integer edad,
		String ubicacion,
		String genero,
		String estadoAdopcion,
		String fotoUrl,
		Long duenoId) {
}
