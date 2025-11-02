package com.education.ztu;

public class Task2 
{
    public static void main(String[] args) 
    {
        Printable p = () -> System.out.println("Task 2");
        p.print();
    }
}