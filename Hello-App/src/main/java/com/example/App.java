package com.example;

public class App{

    public static void main(String[] args) {
        System.out.println("Hello World!");

        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }
        StringBuilder nameBuilder = new StringBuilder();

        for (String name : args) {
            nameBuilder.append(name).append(", ");
        }

        String finalNames = nameBuilder.substring(0, nameBuilder.length() - 2);

        System.out.println("Hello, " + finalNames + "!");
    }
}