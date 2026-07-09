package org.example;

import java.util.Scanner;

// Esta clase enseña operaciones matematicas basicas.
public class BasicOperations {
    public static void main(String[] args) {
        // Creamos un Scanner para pedir numeros al usuario.
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Basic Operations ===");

        System.out.print("Enter the first number: ");
        // double permite trabajar con numeros decimales.
        double firstNumber = scanner.nextDouble();

        System.out.print("Enter the second number: ");
        double secondNumber = scanner.nextDouble();

        // Limpiamos el salto de linea pendiente despues de leer numeros.
        scanner.nextLine();

        // Guardamos cada operacion en una variable para que el codigo sea mas claro.
        double sum = firstNumber + secondNumber;
        double subtraction = firstNumber - secondNumber;
        double multiplication = firstNumber * secondNumber;

        System.out.println("Sum: " + sum);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);

        // Antes de dividir revisamos que el segundo numero no sea cero.
        if (secondNumber != 0) {
            double division = firstNumber / secondNumber;
            System.out.println("Division: " + division);
        } else {
            // Dividir entre cero produce error, por eso mostramos un mensaje.
            System.out.println("Cannot divide by zero.");
        }
    }
}