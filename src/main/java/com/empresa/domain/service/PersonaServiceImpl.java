package com.empresa.domain.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.empresa.domain.dto.Persona;
import com.empresa.domain.portout.PersonaPortOut;

@Service
public class PersonaServiceImpl implements PersonaService{
	private final PersonaPortOut personaPortOut;
	
	
	public PersonaServiceImpl(PersonaPortOut personaPortOut) {
		super();
		this.personaPortOut = personaPortOut;
	}
	/**logica de negocio filtro mayor de edad**/
	@Override
	public List<Persona> getPersonaMayoresEdad() {
		// TODO Auto-generated method stub
		List<Persona> personas = personaPortOut.getPersona();
		return personas.stream()
                .filter(p -> p.getEdad() >= 18)
                .collect(Collectors.toList());
	}
}
