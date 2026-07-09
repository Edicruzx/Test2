package org.example;

import java.util.Scanner;

// Esta clase enseña metodos utiles de String.
public class StringMethods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== String Methods ===");

        System.out.print("Enter a phrase: ");
        String phrase = scanner.nextLine();

        // length cuenta caracteres.
        System.out.println("Length: " + phrase.length());

        // toUpperCase convierte a mayusculas.
        System.out.println("Uppercase: " + phrase.toUpperCase());

        // toLowerCase convierte a minusculas.
        System.out.println("Lowercase: " + phrase.toLowerCase());

        // trim quita espacios al inicio y al final.
        System.out.println("Without external spaces: " + phrase.trim());

        // contains revisa si un texto contiene otro texto.
        System.out.println("Contains Java: " + phrase.contains("Java"));
    }
}