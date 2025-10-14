package com.education.ztu;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task6 {
    public static void main(String[] args) {
        //я не знаю коли почалась ця лабораторна...
        LocalDateTime dateTime = LocalDateTime.of(2025, 9, 5, 10, 30, 0);

        System.out.println("День тижня: " + dateTime.getDayOfWeek());
        System.out.println("День у році: " + dateTime.getDayOfYear());
        System.out.println("Місяць: " + dateTime.getMonthValue());
        System.out.println("Рік: " + dateTime.getYear());
        System.out.println("Години: " + dateTime.getHour());
        System.out.println("Хвилини: " + dateTime.getMinute());
        System.out.println("Секунди: " + dateTime.getSecond());
        System.out.println("Рік високосний: " + dateTime.toLocalDate().isLeapYear());

        LocalDateTime dateTimeNow = LocalDateTime.now();

        System.out.println("Порівняння поточної дати з датою лабораторної (isAfter): " + dateTimeNow.isAfter(dateTime));
        System.out.println("Порівняння поточної дати з датою лабораторної (isBefore): " + dateTimeNow.isBefore(dateTime));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        dateTimeNow = dateTimeNow.plusDays(10).plusMinutes(30);
        
        System.out.println("Поточна дата + 10 днів та + 30 хвилин: " + dateTimeNow.format(formatter));
    }
}
