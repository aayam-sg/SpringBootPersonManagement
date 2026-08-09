package com.jpapractice.crud.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jpapractice.crud.entity.Person;
import com.jpapractice.crud.repository.PersonRepository;

@Service
public class PersonService {
    private final PersonRepository personRepository;

    PersonService(PersonRepository personRepository){
        this.personRepository = personRepository;
    }

    public Person findById(Long pid){
        return personRepository.findById(pid).get();
    }

    public Person savePerson(Person person){
        return personRepository.save(person);
    }

    public List<Person> getAllPersons(){
        return personRepository.findAll();
    }

    public Person updatePerson(Long pid, Person person){
        Person dbperson = personRepository.findById(pid).get();
        dbperson.setName(person.getName());
        dbperson.setAge(person.getAge());
        dbperson.setGender(person.getGender());
        return personRepository.save(dbperson);
    }

    public Person deletePerson(Long pid){
        Person dbperson = personRepository.findById(pid).get();
        personRepository.delete(dbperson);
        return dbperson;
    }
}
