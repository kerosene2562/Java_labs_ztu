package com.education.ztu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Task3 {
    public static void main(String[] args) {
        Product product1 = new Product("product1", 10.0);
        Product product2 = new Product("product2", 20.0);
        Product product3 = new Product("product3", 30.0);
        Product product4 = new Product("product4", 25.0);
        Product product5 = new Product("product5", 15.0);

        ArrayList<Product> productList = new ArrayList<Product>();
        productList.add(product1);
        productList.add(product2);
        System.out.println("first list: ");
        for (Product product : productList) {
            System.out.println(product.getFullInfo() + " ");
        }

        ArrayList<Product> mainList = new ArrayList<Product>();
        mainList.addAll(productList);
        System.out.println("added first list to main list: ");
        for (Product product : mainList) {
            System.out.println(product.getFullInfo() + " ");
        }
        mainList.add(product3);
        mainList.add(product4);
        mainList.add(product5);
        mainList.add(product4);
        System.out.println("added other products to main list: ");
        for (Product product : mainList) {
            System.out.println(product.getFullInfo() + " ");
        }

        System.out.println("get second index (third product) from main list: " + mainList.get(2).getFullInfo());

        System.out.println("index of product3 in main list: " + mainList.indexOf(product3));

        System.out.println("list index of product4 in main list: " + mainList.lastIndexOf(product4));

        Iterator<Product> mainIterator = mainList.iterator();
        System.out.println("output product using iterator: ");
        while(mainIterator.hasNext())
        {
            System.out.println(mainIterator.next().getFullInfo());
        }

        ListIterator<Product> mainListIterator = mainList.listIterator();
        System.out.println("output product using list iterator: ");
        while(mainListIterator.hasNext())
        {
            System.out.println(mainListIterator.next().getFullInfo());
        }

        mainList.remove(product3);
        mainListIterator = mainList.listIterator();
        System.out.println("delete product3 and output main list using list iterator: ");
        while(mainListIterator.hasNext())
        {
            System.out.println(mainListIterator.next().getFullInfo());
        }

        mainList.set(2, product5);
        System.out.println("set product5 on second index and output in reverse main list using list iterator: ");
        while(mainListIterator.hasPrevious())
        {
            System.out.println(mainListIterator.previous().getFullInfo());
        }

        Collections.sort(mainList);
        System.out.println("sorted main list by cost: ");
        for (Product product : mainList) {
            System.out.println(product.getFullInfo());
        }

        List<Product> subList = mainList.subList(1, 3);
        System.out.println("sublist from 1 to 3 index: ");
        for (Product product : subList) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("did main list contains product2?: " + mainList.contains(product2));

        System.out.println("size of main list: " + mainList.size());

        Object[] mainArr = mainList.toArray();
        System.out.println("Array from main list: ");
        for(int i = 0; i < mainArr.length; ++i)
        {
            Product p = (Product) mainArr[i];
            System.out.println(p.getFullInfo());
        }

        ArrayList<Product> deleteList = new ArrayList<Product>();
        deleteList.add(product3);
        deleteList.add(product4);
        System.out.println("added products to delete list: ");
        for (Product product : deleteList) {
            System.out.println(product.getFullInfo());
        }
        mainList.retainAll(deleteList);
        System.out.println("main list after retain: ");
        for (Product product : mainList) {
            System.out.println(product.getFullInfo());
        }

        mainList.clear();
        System.out.println("main list after clear: ");
        for (Product product : mainList) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("is main list empty?: " + mainList.isEmpty());
    }
}