package com.duoc.frontendS8.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/", "/login", "/logout", "/css/**", "/error", "/mascotas/**").permitAll()
						.requestMatchers("/animales/**").hasAnyRole("COORDINADOR", "GESTOR")
						.requestMatchers("/duenos/**").hasAnyRole("COORDINADOR", "GESTOR")
						.requestMatchers("/veterinarios/nuevo").hasRole("COORDINADOR")
						.requestMatchers("/veterinarios/*/editar").hasRole("COORDINADOR")
						.requestMatchers(HttpMethod.POST, "/veterinarios").hasRole("COORDINADOR")
						.requestMatchers(HttpMethod.POST, "/veterinarios/*/actualizar").hasRole("COORDINADOR")
						.requestMatchers(HttpMethod.POST, "/veterinarios/*/eliminar").hasRole("COORDINADOR")
						.requestMatchers("/veterinarios/**").hasAnyRole("COORDINADOR", "VETERINARIO")
						.requestMatchers("/citas/**").hasAnyRole("COORDINADOR", "VETERINARIO")
						.requestMatchers("/registros-medicos/**").hasAnyRole("COORDINADOR", "VETERINARIO")
						.requestMatchers("/facturas/**").hasAnyRole("COORDINADOR", "VETERINARIO"))
				.formLogin(form -> form.disable())
				.httpBasic(basic -> basic.disable())
				.logout(logout -> logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/")
						.invalidateHttpSession(true)
						.clearAuthentication(true)
						.permitAll())
				.csrf(Customizer.withDefaults());
		return http.build();
	}
}
