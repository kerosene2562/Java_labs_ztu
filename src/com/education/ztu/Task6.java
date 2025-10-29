package com.education.ztu;

public class Task6 {
    public static void main(String[] args) {
        InputData data = new InputData();
        Reader reader = new Reader(data);
        Printer printer = new Printer(data);
        reader.start();
        printer.start();
    }
}
