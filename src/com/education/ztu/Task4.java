package com.education.ztu;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Task4 {
    private ArrayList<Clothes> clothes = new ArrayList<>();

    public void addClothes(String name, String category, double price)
    {
        this.clothes.add(new Clothes(name, category, price));
    }

    public void getCheck(Locale locale)
    {
        ResourceBundle bundle = ResourceBundle.getBundle("resources.data", locale);

        NumberFormat currency = NumberFormat.getCurrencyInstance(locale);
        Double total = 0.0;
        Formatter formatter = new Formatter();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        formatter.format(bundle.getString("dateTime") + " %30s%n", LocalDateTime.now().format(dateTimeFormatter));
        formatter.format("===================================================%n");
        formatter.format("%s%10s%20s%15s%n", "№", bundle.getString("product"), bundle.getString("category"), bundle.getString("price"));
        formatter.format("===================================================%n");
        for (int i = 0; i < clothes.size(); ++i) {
            Clothes item = clothes.get(i);
            total += item.getPrice();
            formatter.format("%-6d%-16s%-20s%-8s%n", i + 1, bundle.getString(item.getName()),  bundle.getString(item.getCategory()),  currency.format(item.getPrice()));
        }
        formatter.format("===================================================%n");
        formatter.format(bundle.getString("total") + ":%43s", currency.format(total));
        System.out.println(formatter.toString());
        formatter.close();
    }
}
