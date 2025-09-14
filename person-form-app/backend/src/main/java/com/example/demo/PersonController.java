package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/persons")
@CrossOrigin(origins = "*")
public class PersonController {
    private final PersonRepository repo;
    public PersonController(PersonRepository repo) {
        this.repo = repo;
    }
    @PostMapping
    public Person savePerson(@RequestBody Person person) {
        return repo.save(person);
    }
    @GetMapping
    public List<Person> getAllPersons() {
        return repo.findAll();
    }
}
