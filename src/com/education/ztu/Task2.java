package com.education.ztu;

public class Task2 {
    public static void main(String[] args) {
        String str = "I learn Java!!!";
        System.out.println(str);

        System.out.println("Last symbol is: " + str.charAt(str.length() - 1));

        System.out.println("string '" + str + "'' ends with \'!!!\'': " + str.endsWith("!!!"));

        System.out.println("string '" + str + "'' starts with \'I learn\'': " + str.startsWith("I learn"));

        System.out.print("string '" + str + "'' contain \'Java\'': ");
        if(str.indexOf("Java") == -1)
        {
            System.out.print("false\n");
        }
        else
        {
            System.out.print("true\n");
        }

        System.out.println("in string '" + str + "'' position of \'Java\'' starts at: " + (str.indexOf("Java") + 1) + " ends at: " + (str.indexOf("Java") + 4));

        String replacedStr = str.replace("a", "o");
        System.out.println("String after replace a to o: " + replacedStr);

        System.out.println("String in upper case: " + str.toUpperCase());

        System.out.println("String in lower case: " + str.toLowerCase());

        str = str.replace("Java", "");
        System.out.println("String without \'Java\': " + str);
    }
}
