package com.education.ztu;

public class Product implements Comparable<Product> {
    private String name;
    private Double cost;

    public Product(String name, Double cost)
    {
        this.name = name;
        this.cost = cost;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return this.name;
    }

    public void setCost(Double cost)
    {
        if(cost > 0.0)
        {
            this.cost = cost;
        }
        else
        {
            System.out.println("cost cant be negative!");
        }
    }
    public Double getCost()
    {
        return this.cost;
    }

    public String getFullInfo()
    {
        return "Name: " + this.name + ", cost: " + this.cost;
    }

    @Override
    public int compareTo(Product product)
    {
        return (int)(this.getCost() - product.getCost());
    }
}
