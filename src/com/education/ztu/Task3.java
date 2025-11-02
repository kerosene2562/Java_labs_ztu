package com.education.ztu;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Task3 
{
    public static void main(String[] args) {
        // 2
        Predicate<String> p = str -> {
            try 
            {
                Integer.parseInt(str);
                return true;
            } 
            catch (Exception e) 
            {
                return false;
            }
        };

        String input = "123f";
        if(p.test(input))
        {
            System.out.println(input + " is number");
        }
        else
        {
            System.out.println(input + " is not a number!");
        }

        // 3
        Predicate<String> notEmpty = str -> !str.isEmpty();
        input = "";
        if(p.and(notEmpty).test(input))
        {
            System.out.println(input + " is number and not empty");
        }
        else
        {
            System.out.println("string is not a number or empty!");
        }

        input = "132";
        if(p.and(notEmpty).test(input))
        {
            System.out.println(input + " is number and not empty");
        }
        else
        {
            System.out.println("string is not a number or empty!");
        }

        // 4
        Consumer<String> start = (str) -> System.out.println(str);
        Consumer<String> end = (str) -> System.out.println("Пара закінчилася о 9:50");

        start.andThen(end).accept("Пара почалася о 8:30");

        // 5 
        Supplier<String> sup = () -> "supplier task".toUpperCase();
        System.out.println(sup.get());

        // 6
        Function<String, Integer> func = (str) -> {
            String[] strArr = str.split(" ");
            int sum = 0;
            for (String strNumber : strArr) {
                sum += Integer.parseInt(strNumber);
            }
            return sum;
        };

        input = "1 2 3 4 5 6";
        System.out.println("sum of int string: " + func.apply(input));
    }
}