package com.example.sccon_challenge.controller;

import com.example.sccon_challenge.dto.PersonDTO;
import com.example.sccon_challenge.entity.Person;
import com.example.sccon_challenge.mapper.PersonMapper;
import com.example.sccon_challenge.service.PersonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    private final PersonService personService;
    private final PersonMapper personMapper;

    public PersonController(PersonService personService, PersonMapper personMapper) {
        this.personService = personService;
        this.personMapper = personMapper;
    }

    @GetMapping
    public ResponseEntity<List<PersonDTO>> findAll() {
        List<PersonDTO> PersonDTO = personService.findAll().stream().map(personMapper::toPersonDTO).toList();
        return ResponseEntity.ok(PersonDTO);
    }

    @PostMapping
    public ResponseEntity<PersonDTO> createPerson(@RequestBody PersonDTO personDTO) {
        Person person = personMapper.toPerson(personDTO);
        Person savedPerson = personService.save(person);
        PersonDTO responseDTO = personMapper.toPersonDTO(savedPerson);
        return ResponseEntity.status(201).body(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable Long id) {
        personService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonDTO> updatePerson(@PathVariable Long id, @RequestBody PersonDTO personDTO) {
        Person person = personMapper.toPerson(personDTO);
        person.setId(id);
        Person updatedPerson = personService.update(person);
        PersonDTO responseDTO = personMapper.toPersonDTO(updatedPerson);
        return ResponseEntity.ok(responseDTO);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PersonDTO> updatePersonPartially(@PathVariable Long id, @RequestBody PersonDTO personDTO) {
        Person partialPerson = personMapper.toPerson(personDTO);
        Person updatedPerson = personService.updatePartially(id, partialPerson);
        PersonDTO responseDTO = personMapper.toPersonDTO(updatedPerson);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonDTO> findPersonById(@PathVariable Long id) {
        Person person = personService.findPersonById(id);
        PersonDTO responseDTO = personMapper.toPersonDTO(person);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/{id}/age")
    public ResponseEntity<String> getPersonAge(@PathVariable Long id, @RequestParam String output) {
        Person person = personService.findPersonById(id);
        String ageResult = personService.calculateAge(person, output);
        return ResponseEntity.ok(ageResult);
    }

    @GetMapping("/{id}/salary")
    public ResponseEntity<BigDecimal> getPersonSalary(@PathVariable Long id, @RequestParam String output) {
        Person person = personService.findPersonById(id);
        BigDecimal salary = personService.calculateSalary(person, output);
        return ResponseEntity.ok(salary);
    }

}
