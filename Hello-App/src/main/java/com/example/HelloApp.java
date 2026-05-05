// package com.example;

// public class HelloApp {

//     public static void main(String[] args) {
        
//         // Default name
//         String name = "World";

//         // Check if a name is provided as a command-line argument
//         if (args.length > 0) {
//             name = args[0]; // Use the provided name
//         }

//         // Print the greeting
//         System.out.println("Hello, " + name + "!");
//     }
// }

public class Main {
    public static void main(String[] args) {
        String name = args[0];
        System.out.println("Hello," + name+ "!");
    }
    public static void main(String[] args){
        String name = "World";

        if(args.length > 0){
            name = args[0];
        }
        System.out.println("Hello" + name + "!");
    } 
}