package org.example;

import java.util.Scanner;

// Esta clase enseña excepciones.
// Una excepcion es un error que ocurre mientras el programa se ejecuta.
public class ExceptionsLesson {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Exceptions ===");

        try {
            System.out.print("Enter first number: ");
            int firstNumber = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter second number: ");
            int secondNumber = Integer.parseInt(scanner.nextLine());

            int result = firstNumber / secondNumber;
            System.out.println("Result: " + result);

        // catch captura un error para que el programa no se cierre de golpe.
        } catch (NumberFormatException error) {
            System.out.println("You must enter valid integer numbers.");
        } catch (ArithmeticException error) {
            System.out.println("You cannot divide by zero.");
        } finally {
            // finally se ejecuta aunque haya error o no haya error.
            System.out.println("Exception lesson finished.");
        }
    }
}