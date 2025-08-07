package com.example.sccon_challenge.service;

import com.example.sccon_challenge.Exception.IdAlreadyExistsException;
import com.example.sccon_challenge.Exception.InvalidOutputParameterException;
import com.example.sccon_challenge.Exception.PersonNotFoundException;
import com.example.sccon_challenge.entity.Person;
import com.example.sccon_challenge.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> findAll() {
        return personRepository.findAll().stream().sorted((p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName()))
                .toList();
    }

    public Person save(Person person) {
        verifyId(person);
        return personRepository.save(person);
    }

    public void delete(Long id) {
        if (!personRepository.existsById(id)) {
            throw new PersonNotFoundException("Person not found with ID: " + id);
        }
        personRepository.deleteById(id);
    }

    public Person update(Person person) {
        if (!personRepository.existsById(person.getId())) {
            throw new PersonNotFoundException("Person not found with ID: " + person.getId());
        }
        return personRepository.save(person);
    }

    public Person updatePartially(Long id, Person partialPerson) {
        if (!personRepository.existsById(id)) {
            throw new PersonNotFoundException("Person not found with ID: " + id);
        }
        Person existingPerson = personRepository.findById(id);
        System.out.println(existingPerson.getBirthDate());

        if (partialPerson.getName() != null) {
            existingPerson.setName(partialPerson.getName());
        }
        if (partialPerson.getBirthDate() != null) {
            existingPerson.setBirthDate(partialPerson.getBirthDate());
        }
        if (partialPerson.getAdmissionDate() != null) {
            existingPerson.setAdmissionDate(partialPerson.getAdmissionDate());
        }

        return personRepository.save(existingPerson);
    }

    public Person findPersonById(Long id) {
        if (!personRepository.existsById(id)) {
            throw new PersonNotFoundException("Person not found with ID: " + id);
        }
        return personRepository.findById(id);
    }

    public String calculateAge(Person person, String output) {
        LocalDate birthDate = person.getBirthDate();
        LocalDate currentDate = LocalDate.now();
        Period period = Period.between(birthDate, currentDate);

        return switch (output.toLowerCase()) {
            case "years" -> String.valueOf(period.getYears());
            case "months" -> String.valueOf(period.toTotalMonths());
            case "days" -> String.valueOf(ChronoUnit.DAYS.between(birthDate, currentDate));
            default ->
                    throw new InvalidOutputParameterException("Invalid output parameter: " + output + ". Valid options are: years, months, days.");
        };
    }

    public BigDecimal calculateSalary(Person person, String output) {
        LocalDate admissionDate = person.getAdmissionDate();
        LocalDate currentDate = LocalDate.now();
        long totalYears = ChronoUnit.YEARS.between(admissionDate, currentDate);
        BigDecimal currentSalary = BigDecimal.valueOf(1558.00);

        for (int i = 0; i < totalYears; i++) {
            currentSalary = currentSalary.multiply(BigDecimal.valueOf(1.18)).add(BigDecimal.valueOf(500));
        }

        return switch (output.toLowerCase()) {
            case "full" -> currentSalary.setScale(2, RoundingMode.HALF_UP);
            case "min" -> currentSalary.divide(BigDecimal.valueOf(1302.0), 2, RoundingMode.HALF_UP);
            default ->
                    throw new InvalidOutputParameterException("Invalid output parameter: " + output + ". Valid options are: min or full.");
        };
    }

    private void verifyId(Person person) {
        if (person.getId() == null) {
            person.setId(personRepository.getBiggestId() + 1L);
        }

        for (Person existingPerson : personRepository.findAll()) {
            if (existingPerson.getId().equals(person.getId())) {
                throw new IdAlreadyExistsException("ID already exists: " + person.getId());
            }
        }
    }
}
