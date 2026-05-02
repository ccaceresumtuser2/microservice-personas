package com.empresa.infrastructure.web.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.domain.dto.Persona;
import com.empresa.domain.portin.PersonaPortIn;
import com.empresa.infrastructure.web.response.ApiResponse;

@RestController
@RequestMapping("/api/persona")
@CrossOrigin("*")
public class PersonaController {
	private final PersonaPortIn personaPortin;

	public PersonaController(PersonaPortIn personaPortin) {
		super();
		this.personaPortin = personaPortin;
	}
	@GetMapping("getmayoresedad")
	public ResponseEntity<ApiResponse<List<Persona>>> getPesona(){
		try {
			List<Persona> personas = personaPortin.viewPersonaMayoresEdad();
			if(personas.isEmpty()) {
				return ResponseEntity.ok(ApiResponse.success(null, "Lista Vacia"));
			}
			return ResponseEntity.ok(ApiResponse.success(personas, "Lista Obtenida Correctamente"));
		}
		catch(Exception e) {
			return ResponseEntity.internalServerError().body(ApiResponse.error("Error interno", e.getMessage()));
		}
	}
}
