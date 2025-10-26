package com.education.ztu;

import java.util.Locale;

public class Task3 {
    public static void main(String[] args) {
        WorkWithCheck check = new WorkWithCheck();
        check.addClothes("jeans", "women", 1500.78);
        check.addClothes("skirt", "women", 1000.56);
        check.addClothes("tie", "men", 500.78);
        check.addClothes("dress", "women", 1500.78);
        check.addClothes("shirt", "men", 1500.78);
        check.addClothes("belt", "men", 900.50);
        check.addClothes("coat", "women", 3200.00);
        check.addClothes("jacket", "men", 2500.25);
        check.addClothes("socks", "men", 150.99);
        check.addClothes("blouse", "women", 1200.75);
        check.writeCheck(new Locale("uk", "UA"));
        check.readCheck();
    }
}
