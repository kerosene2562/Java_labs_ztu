package com.education.ztu.game;

public abstract class Participant implements Cloneable, Comparable<Participant>  {
    private String name;
    private int age;

    public Participant(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override 
    public Participant clone() throws CloneNotSupportedException{
        return (Participant) super.clone();
    }

    @Override
    public int hashCode()
    {
        return name.hashCode() + age;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) return false;
        Participant other = (Participant) obj;
        return this.age == other.age && this.name.equals(other.name);
    }

    @Override
    public String toString()
    {
        return "name: " + this.getName() + " age: " + this.getAge();
    }

    @Override
    public int compareTo(Participant par)
    {
        return this.getName().compareTo(par.getName());
    }
}
