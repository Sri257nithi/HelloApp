package com.example;

public class App {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        StringBuilder nameBuilder = new StringBuilder();
        boolean first = true;
        String message;

        if (args.length > 0) {

            message = "Hello, " + String.join(", ", args) + "!";

        } else {

            for (String name : args) {
                if (!first) {
                    nameBuilder.append(", ");
                }
                nameBuilder.append(name);
                first = false;
            }

            message = "Hello, World!";
        }

        System.out.println("Hello, " + nameBuilder.toString() + "!");
        System.out.println(message);
    }
}