package com.empresa.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.empresa.domain.dto.Persona;
import com.empresa.domain.portin.PersonaPortIn;
import com.empresa.domain.service.PersonaService;

@Service
public class PersonaUseCase implements PersonaPortIn{
	private final PersonaService personaService;
		
	
	public PersonaUseCase(PersonaService personaService) {
		super();
		this.personaService = personaService;
	}

	@Override
	public List<Persona> viewPersonaMayoresEdad() {
		// TODO Auto-generated method stub
		return personaService.getPersonaMayoresEdad();
	}

}
