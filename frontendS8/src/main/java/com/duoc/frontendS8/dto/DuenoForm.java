package com.duoc.frontendS8.dto;

import jakarta.validation.constraints.NotBlank;

public record DuenoForm(
		@NotBlank String nombreCompleto,
		String email,
		String telefono,
		String direccion) {
}
