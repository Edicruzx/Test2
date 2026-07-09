package org.example;

import java.util.Scanner;

// Esta clase enseña metodos.
// Un metodo es un bloque de codigo que podemos ejecutar cuando lo necesitemos.
public class Methods {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Methods ===");

        // Llamamos a un metodo que muestra un mensaje.
        showWelcomeMessage();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter the first grade: ");
        double firstGrade = scanner.nextDouble();

        System.out.print("Enter the second grade: ");
        double secondGrade = scanner.nextDouble();
        scanner.nextLine();

        // Llamamos a un metodo que calcula y devuelve el promedio.
        double average = calculateAverage(firstGrade, secondGrade);

        // Llamamos a un metodo que muestra el resultado final.
        showStudentResult(name, average);
    }

    // void significa que este metodo no devuelve ningun valor.
    public static void showWelcomeMessage() {
        System.out.println("A method is a block of code that we can reuse.");
    }

    // Este metodo recibe dos notas y devuelve un double.
    // return envia el resultado al lugar donde se llamo el metodo.
    public static double calculateAverage(double firstGrade, double secondGrade) {
        return (firstGrade + secondGrade) / 2;
    }

    // Este metodo recibe datos y los usa para mostrar un resultado.
    public static void showStudentResult(String name, double average) {
        System.out.println();
        System.out.println("Student: " + name);
        System.out.println("Average: " + average);

        if (average >= 11) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }
}