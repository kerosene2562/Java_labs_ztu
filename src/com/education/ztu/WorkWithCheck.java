package com.education.ztu;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class WorkWithCheck {
    private ArrayList<Clothes> clothes = new ArrayList<>();

    public void addClothes(String name, String category, double price)
    {
        this.clothes.add(new Clothes(name, category, price));
    }

    public void writeCheck(Locale locale)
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
        try
        {
            FileWriter writer = new FileWriter("src/com/education/ztu/check.txt");
            writer.write(formatter.toString());
            writer.close();
        }
        catch(Exception e)
        {
            System.err.println(e);
        }
        formatter.close();
    }

    public void readCheck()
    {
        try
        {
            BufferedReader reader = new BufferedReader(new FileReader("src/com/education/ztu/check.txt"));
            String str;
            while((str = reader.readLine()) != null)
            {
                System.out.println(str);
            }
            reader.close();
        } 
        catch (Exception e) 
        {
            System.err.println(e);
        }
    }
}
