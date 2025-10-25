package com.education.ztu;

import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class Task5 {
    public static void main(String[] args) {
        TreeSet<Product> mainSet = new TreeSet<>();
        Product product1 = new Product("product1", 10.0);
        Product product2 = new Product("product2", 20.0);
        Product product3 = new Product("product3", 30.0);
        Product product4 = new Product("product4", 25.0);
        Product product5 = new Product("product5", 15.0);  
        mainSet.add(product1);
        mainSet.add(product2);
        mainSet.add(product3);
        mainSet.add(product4);
        mainSet.add(product5);
        System.out.println("added 5 elements to set: ");
        for (Product product : mainSet) {
            System.out.println(product.getFullInfo());
        }
        
        System.out.println("first of set: " + mainSet.first().getFullInfo());

        System.out.println("last of set: " + mainSet.last().getFullInfo());

        System.out.println("head set: ");
        for (Product product : mainSet.headSet(product2)) {
            System.out.println(product.getFullInfo());
        }

        SortedSet<Product> mainSubSet = mainSet.subSet(product1, product4);
        System.out.println("subSet: ");
        for (Product product : mainSubSet) {
            System.out.println(product.getFullInfo());
        }

        SortedSet<Product> mainTailSet = mainSet.tailSet(product3);
        System.out.println("tailSet: ");
        for (Product product : mainTailSet) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("Ceiling than product2: " + mainSet.ceiling(product2).getFullInfo());

        System.out.println("Floor than product3: " + mainSet.floor(product3).getFullInfo());

        System.out.println("Higher product1: " + mainSet.higher(product1).getFullInfo());

        System.out.println("Lower product4: " + mainSet.lower(product4).getFullInfo());

        System.out.println("Lowest product remove (pollFirst): " + mainSet.pollFirst().getFullInfo());

        System.out.println("Highest product remove (pollLast): " + mainSet.pollLast().getFullInfo());

        NavigableSet<Product> navSet = mainSet.descendingSet();

        System.out.println("descending set:");
        for (Product product : navSet) {
            System.out.println(product.getFullInfo());
        }
    }
}