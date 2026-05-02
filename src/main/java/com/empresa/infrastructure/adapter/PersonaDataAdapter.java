package com.empresa.infrastructure.adapter;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.empresa.domain.dto.Persona;
import com.empresa.domain.portout.PersonaPortOut;

@Component
public class PersonaDataAdapter implements PersonaPortOut{

	@Override
	public List<Persona> getPersona() {
		List<Persona> personas = new ArrayList<>();
		personas.add(new Persona(1L, "Carlos", "Perez", 25));
        personas.add(new Persona(2L, "Ana", "Gomez", 17));
        personas.add(new Persona(3L, "Luis", "Martinez", 30));
        personas.add(new Persona(4L, "Sofia", "Lopez", 15));
        personas.add(new Persona(5L, "Pedro", "Ramirez", 40));
        personas.add(new Persona(6L, "Maria", "Torres", 12));
        personas.add(new Persona(7L, "Jorge", "Diaz", 18));
        personas.add(new Persona(8L, "Lucia", "Vargas", 16));
        personas.add(new Persona(9L, "Andres", "Castro", 50));
        personas.add(new Persona(10L, "Camila", "Rojas", 14));
        personas.add(new Persona(11L, "Miguel", "Morales", 22));
        personas.add(new Persona(12L, "Valentina", "Herrera", 13));
        personas.add(new Persona(13L, "Fernando", "Ortega", 35));
        personas.add(new Persona(14L, "Daniela", "Silva", 19));
        personas.add(new Persona(15L, "Ricardo", "Mendoza", 28));
        personas.add(new Persona(16L, "Paula", "Cruz", 11));
        personas.add(new Persona(17L, "Hugo", "Navarro", 45));
        personas.add(new Persona(18L, "Natalia", "Reyes", 10));
        personas.add(new Persona(19L, "Esteban", "Gutierrez", 60));
        personas.add(new Persona(20L, "Isabella", "Pineda", 28));
		return personas;
	}
}
