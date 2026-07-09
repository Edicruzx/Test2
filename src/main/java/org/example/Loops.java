package org.example;

import java.util.Scanner;

// Esta clase enseña bucles, empezando con for.
public class Loops {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Loops ===");

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Multiplication table of " + number + ":");

        // for repite un bloque de codigo una cantidad controlada de veces.
        // counter empieza en 1, se repite mientras sea menor o igual a 10,
        // y aumenta de 1 en 1 con counter++.
        for (int counter = 1; counter <= 10; counter++) {
            int result = number * counter;
            System.out.println(number + " x " + counter + " = " + result);
        }
    }
}