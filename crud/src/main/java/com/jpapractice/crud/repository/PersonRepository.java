package com.jpapractice.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpapractice.crud.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {
    
}
