package com.education.ztu;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Task2.main(args);

        Task3.main(args);

        Task4 task4 = new Task4();
        task4.addClothes("jeans", "women", 1500.78);
        task4.addClothes("skirt", "women", 1000.56);
        task4.addClothes("tie", "men", 500.78);
        task4.addClothes("dress", "women", 1500.78);
        task4.addClothes("shirt", "men", 1500.78);
        task4.addClothes("belt", "men", 900.50);
        task4.addClothes("coat", "women", 3200.00);
        task4.addClothes("jacket", "men", 2500.25);
        task4.addClothes("socks", "men", 150.99);
        task4.addClothes("blouse", "women", 1200.75);
        task4.getCheck(new Locale("pl", "PL"));
        task4.getCheck(new Locale("uk", "UA"));
        task4.getCheck(new Locale("en", "US"));

        Task6 dateTime = new Task6();
        dateTime.main(args);
    }
}