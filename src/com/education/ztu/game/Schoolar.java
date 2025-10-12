package com.education.ztu.game;

public class Schoolar extends Participant{
    public Schoolar(String name, int age) {
        super(name, age);
    }
    
    @Override
    public String toString()
    {
        return "this is Schoolar name: " + this.getName() + " age: " + this.getAge();
    }
}
