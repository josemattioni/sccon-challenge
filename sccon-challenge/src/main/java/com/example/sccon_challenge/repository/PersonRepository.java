package com.example.sccon_challenge.repository;

import com.example.sccon_challenge.entity.Person;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class PersonRepository {

    private final Map<Long, Person> pessoaMap = new HashMap<>();

    public PersonRepository() {
        pessoaMap.put(1L, new Person(1L, "joao", LocalDate.of(1990, 1, 1), LocalDate.of(2020, 1, 1)));
        pessoaMap.put(2L, new Person(2L, "maria", LocalDate.of(1995, 5, 15), LocalDate.of(2021, 2, 10)));
        pessoaMap.put(3L, new Person(3L, "jose", LocalDate.of(1992, 8, 20), LocalDate.of(2019, 7, 5)));
    }

    public Person save(Person person) {
        pessoaMap.put(person.getId(), person);
        return person;
    }

    public Person findById(Long id) {
        return pessoaMap.get(id);
    }

    public void deleteById(Long id) {
        pessoaMap.remove(id);
    }

    public Collection<Person> findAll() {
        return pessoaMap.values();
    }

    public Long getBiggestId() {
        return pessoaMap.keySet().stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0L);
    }

    public boolean existsById(Long id) {
        return pessoaMap.containsKey(id);
    }

}
