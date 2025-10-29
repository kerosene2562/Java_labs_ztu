package com.education.ztu;

public class Task4 
{
    public static void main(String[] args) {
        Progression p1 = new Progression();
        Progression p2 = new Progression();
        Progression p3 = new Progression();

        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);
        Thread t3 = new Thread(p3);
        t1.start();
        t2.start();
        t3.start();
    }
}
