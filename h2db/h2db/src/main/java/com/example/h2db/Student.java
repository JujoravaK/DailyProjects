package com.example.h2db;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Student {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    public Student(){}
    /* public Student(){}   required by jpa (hibernate uses it internally)...*/

    public Student(String name){
        /*public Student(String name) -> convenience constructor for quick object creation...*/
        this.name=name;
    }
    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
}
