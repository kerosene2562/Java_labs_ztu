package com.education.ztu;

public class Product {
    public String name;
    public String brand;
    public Double price;
    public Integer count;

    public Product(String name, String brand, Double price, Integer count)
    {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.count = count;
    }

    public String getName()
    {
        return this.name;
    }

    public String getBrand()
    {
        return this.brand;
    }

    public Integer getCount()
    {
        return this.count;
    }

    public Double getPrice()
    {
        return this.price;
    }

    @Override
    public String toString()
    {
        return "бренд: " + this.brand + " назва: " + this.name + " ціна: " + this.price + " кількість: " + this.count;
    }
}
