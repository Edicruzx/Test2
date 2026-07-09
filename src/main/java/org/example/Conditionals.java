package org.example;

import java.util.Scanner;

// Esta clase enseña condicionales: if, else if y else.
public class Conditionals {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Conditionals ===");

        System.out.print("Enter your grade: ");
        double grade = scanner.nextDouble();
        scanner.nextLine();

        // if pregunta si una condicion es verdadera.
        if (grade >= 18) {
            System.out.println("Excellent result.");

        // else if se usa para revisar otra condicion si la anterior fue falsa.
        } else if (grade >= 11) {
            System.out.println("You passed.");

        // else se ejecuta cuando ninguna condicion anterior se cumple.
        } else {
            System.out.println("You need more practice.");
        }
    }
}