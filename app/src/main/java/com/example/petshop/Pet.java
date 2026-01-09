package com.example.petshop;

import java.util.Date;

//Step 8
public abstract class Pet {
    //Part 3
    private String name;
    private Date birthDate;

    //Part 4
    public Pet(String name) {
        this.name = name;
        this.birthDate = new Date();
    }
    public Pet(String name, Date birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    //Part 6
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Date getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    //Step 8
    public abstract String speak();
}