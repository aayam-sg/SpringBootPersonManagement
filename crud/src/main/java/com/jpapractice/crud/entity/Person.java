package com.jpapractice.crud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "myperson")
public class Person {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long pid;

    private String name;
    private Integer age;
    private String gender;
    public Person(Long pid, String name, Integer age, String gender) {
        this.pid = pid;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public Person() {
    }
    public Long getPid() {
        return pid;
    }
    public String getName() {
        return name;
    }
    public Integer getAge() {
        return age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    


}
