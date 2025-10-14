package com.education.ztu;

public class Task3 {
    public static void main(String[] args) {
        int num1 = 4;
        int num2 = 36;
        StringBuffer buffer = new StringBuffer();
        buffer.append(num1 + " + " + num2 + " = " + (num1 + num2) + "\n");
        buffer.append(num1 + " - " + num2 + " = " + (num1 - num2) + "\n");
        buffer.append(num1 + " * " + num2 + " = " + (num1 * num2) + "\n");
        System.out.println(buffer.toString());
        
        System.out.println("заміна за допомогою insert та deleteCharAt");
        while(buffer.indexOf("=") != -1)
        {
            buffer.insert(buffer.indexOf("="), "рівно");
            buffer.deleteCharAt(buffer.indexOf("="));
        }
        System.out.println(buffer.toString());

        buffer.setLength(0);
        buffer.append(num1 + " + " + num2 + " = " + (num1 + num2) + "\n");
        buffer.append(num1 + " - " + num2 + " = " + (num1 - num2) + "\n");
        buffer.append(num1 + " * " + num2 + " = " + (num1 * num2) + "\n");  

        System.out.println("заміна за допомогою replace");
        while(buffer.indexOf("=") != -1)
        {
            int index = buffer.indexOf("=");
            buffer.replace(index, index + 1, "рівно");
        }
        System.out.println(buffer.toString());

        System.out.println("reverse:");
        buffer.reverse();
        System.out.println(buffer.toString());

        System.out.println("Довжина: " + buffer.length() + " capacity: " + buffer.capacity());
    }
}