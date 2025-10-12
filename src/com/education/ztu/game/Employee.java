package com.education.ztu.game;

public class Employee  extends Participant{
    public Employee(String name, int age) {
        super(name, age);
    }

    @Override
    public String toString()
    {
        return "this is Employee name: " + this.getName() + " age: " + this.getAge();
    }
}
