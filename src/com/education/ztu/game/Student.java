package com.education.ztu.game;

public class Student  extends Participant{
    public Student(String name, int age) {
        super(name, age);
    }
    
    @Override
    public String toString()
    {
        return "this is Student name: " + this.getName() + " age: " + this.getAge();
    }
}
