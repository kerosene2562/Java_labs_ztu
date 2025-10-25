package com.education.ztu;

import java.util.ArrayDeque;

public class Task4 {
    public static void main(String[] args) {
        ArrayDeque<Product> mainDeque = new ArrayDeque<Product>();
        Product product1 = new Product("product1", 10.0);
        Product product2 = new Product("product2", 20.0);
        Product product3 = new Product("product3", 30.0);
        mainDeque.push(product1);
        mainDeque.push(product2);
        mainDeque.push(product3);
        System.out.println("Deque after pushing elements:");
        for (Product product : mainDeque) {
            System.out.println(product.getFullInfo());
        }

        mainDeque.offerLast(product1);
        System.out.println("Deque after offerLast product1:");
        for (Product product : mainDeque) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("getFirst in deque: " + mainDeque.getFirst().getFullInfo());

        System.out.println("peekLast in deque: " + mainDeque.peekLast().getFullInfo());

        mainDeque.pop();
        System.out.println("main deque after pop:");
        for (Product product : mainDeque) {
            System.out.println(product.getFullInfo());
        }

        mainDeque.removeLast();
        System.out.println("main deque after removeLast:");
        for (Product product : mainDeque) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("pollLast in mainDeque: " + mainDeque.pollLast().getFullInfo());
        System.out.println("main deque after pollLast:");
        for (Product product : mainDeque) {
            System.out.println(product.getFullInfo());
        }

        System.out.println("size of mainDeque: " + mainDeque.size());

        mainDeque.clear();
        System.out.println("mainDeque after clean: ");
        for (Product product : mainDeque) {
            System.out.println(product.getFullInfo());
        }

        mainDeque.push(product1);
        mainDeque.push(product2);
        mainDeque.push(product3);
        System.out.println("pushed three elements into deque");
        
        System.out.println("is deque empty?: " + mainDeque.isEmpty());
    }
}
