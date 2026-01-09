package com.example.petshop;

//Step 7
public class Cat extends Pet implements Pettable {
    public Cat(String name) {
        super(name);
    }

    //Step 9
    @Override
    public String speak() {
        return "meow";
    }

    @Override
    public Void pet() {
        return null;
    }
}