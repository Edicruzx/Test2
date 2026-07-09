package org.example;

import java.util.ArrayList;
import java.util.Scanner;

// Esta clase enseña ArrayList.
// ArrayList es una lista que puede crecer o reducirse mientras el programa corre.
public class ArrayListLesson {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== ArrayList ===");

        // Creamos una lista de nombres.
        ArrayList<String> names = new ArrayList<>();

        System.out.print("How many names do you want to add? ");
        int totalNames = scanner.nextInt();
        scanner.nextLine();

        for (int counter = 1; counter <= totalNames; counter++) {
            System.out.print("Enter name " + counter + ": ");
            String name = scanner.nextLine();

            // add agrega un elemento a la lista.
            names.add(name);
        }

        System.out.println();
        System.out.println("Saved names:");

        // foreach recorre todos los elementos de la lista.
        for (String name : names) {
            System.out.println("- " + name);
        }

        // size devuelve cuantos elementos tiene la lista.
        System.out.println("Total names: " + names.size());
    }
}