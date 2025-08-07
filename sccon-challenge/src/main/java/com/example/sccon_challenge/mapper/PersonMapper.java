package com.example.sccon_challenge.mapper;

import com.example.sccon_challenge.dto.PersonDTO;
import com.example.sccon_challenge.entity.Person;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public PersonDTO toPersonDTO(Person person) {
        return new PersonDTO(
                person.getId(),
                person.getName(),
                person.getBirthDate(),
                person.getAdmissionDate()
        );
    }

    public Person toPerson(PersonDTO personDTO) {
        return new Person(
                personDTO.id(),
                personDTO.name(),
                personDTO.birthDate(),
                personDTO.admissionDate()
        );
    }
}
