package com.education.ztu;

public class Task2 {
    public static void main(String[] args) {
        System.out.println("login: sasha, pass1: pass_1, confirm password: pass_1 is correct?: " + CheckPass.checkCredentials("sasha", "pass_1", "pass_1"));
        System.out.println("login: sasha*, pass1: pass_1, confirm password: pass_1 is correct?:" + CheckPass.checkCredentials("sasha*", "pass_1", "pass_1"));
        System.out.println("login: sasha, pass1: pass_1, confirm password: pass is correct?:" + CheckPass.checkCredentials("sasha", "pass_1", "pass"));
    }
}
