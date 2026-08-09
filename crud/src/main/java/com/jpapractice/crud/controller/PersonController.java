package com.jpapractice.crud.controller;

import org.springframework.web.bind.annotation.RestController;

import com.jpapractice.crud.entity.Person;
import com.jpapractice.crud.service.PersonService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestParam;

@CrossOrigin(origins = "*")
@RestController
public class PersonController {
    private PersonService personService;

    PersonController(PersonService personService){
        this.personService = personService;
    }

    @GetMapping("/persons/{pid}")
    public Person getPersonsById(@PathVariable Long pid){
        return personService.findById(pid);
    }

    @PostMapping("/persons")
    public Person createPerson(@RequestBody Person person){
        return personService.savePerson(person);
    }

    @GetMapping("/persons/all")
    public List<Person> getAllPersons() {
       return personService.getAllPersons();
    }

    @PutMapping("/persons/{id}")
    public Person updatePerson(@PathVariable Long id, @RequestBody Person person){
        return personService.updatePerson(id, person);
    }

    @DeleteMapping("/persons/{pid}")
    public void deletePerson(@PathVariable Long pid) {
        personService.deletePerson(pid);
    }

    
}
