package com.education.ztu;

import java.util.HashMap;
import java.util.Map;

public class Task6 {
    public static void main(String[] args) {
        HashMap<String, Product> mainMap = new HashMap<>();
        Product product1 = new Product("product1", 10.0);
        Product product2 = new Product("product2", 20.0);
        Product product3 = new Product("product3", 30.0);
        Product product4 = new Product("product4", 25.0);
        Product product5 = new Product("product5", 15.0);  
        mainMap.put("product5", product5);
        mainMap.put("product4", product4);
        mainMap.put("product3", product3);
        mainMap.put("product2", product2);
        mainMap.put("product1", product1);

        System.out.println("added 5 products: ");
        for (Product product : mainMap.values()) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("get product3: " + mainMap.get("product3").getFullInfo());

        System.out.println("contains key product1?: " + mainMap.containsKey("product1"));

        System.out.println("contains value product1?: " + mainMap.containsValue(product1));

        mainMap.putIfAbsent("product11", product1);

        System.out.println("main map after putIfAbsent product11: ");
        for (Product product : mainMap.values()) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("keyset: ");
        for (String key : mainMap.keySet()) {
            System.out.println(key);
        }

        System.out.println("values: ");
        for (Product value  : mainMap.values()) {
            System.out.println(value.getFullInfo());
        }

        mainMap.remove("product3");
        System.out.println("main map after removing product3: ");
        for (Product product : mainMap.values()) {
            System.out.println(product.getFullInfo());
        }
        
        System.out.println("size of main map: " + mainMap.size());

        HashMap<String, Product> newMap = new HashMap<>();
        newMap.put("new1", product3);
        newMap.put("new2", product2);
        System.out.println("new map values: ");
        for (Product product : newMap.values()) {
            System.out.println(product.getFullInfo());
        }

        mainMap.putAll(newMap);
        System.out.println("main map after putting new map: ");
        for (Product product : mainMap.values()) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("entry set: ");
        for (Map.Entry<String, Product> entry : mainMap.entrySet()) {
            System.out.println("Key: " + entry.getKey() + " value: " + entry.getValue().getFullInfo());
            entry.setValue(product1);
        }

        System.out.println("main map after setting all values in product1 (using entry set): ");
        for (Product product : mainMap.values()) {
            System.out.println(product.getFullInfo());
        }

        mainMap.clear();
        System.out.println("main map after clear: ");
        for (Product product : mainMap.values()) {
            System.out.println(product.getFullInfo());
        }
    }
}
