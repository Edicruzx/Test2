package org.example;

import java.util.Scanner;

// Esta clase enseña programacion orientada a objetos.
// En Java usamos clases para crear objetos.
public class ClassesAndObjects {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Classes and Objects ===");

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student age: ");
        int age = scanner.nextInt();

        System.out.print("Enter first grade: ");
        double firstGrade = scanner.nextDouble();

        System.out.print("Enter second grade: ");
        double secondGrade = scanner.nextDouble();
        scanner.nextLine();

        // Aqui creamos un objeto de la clase Student.
        // El objeto student guarda su propio nombre, edad y notas.
        Student student = new Student(name, age, firstGrade, secondGrade);

        System.out.println();
        student.showInformation();
    }
}

// Student es una clase modelo.
// Sirve como molde para crear estudiantes.
class Student {
    // Estos son atributos.
    // Un atributo es una variable que pertenece a un objeto.
    String name;
    int age;
    double firstGrade;
    double secondGrade;

    // Este es el constructor.
    // Se ejecuta cuando usamos new Student(...).
    Student(String name, int age, double firstGrade, double secondGrade) {
        this.name = name;
        this.age = age;
        this.firstGrade = firstGrade;
        this.secondGrade = secondGrade;
    }

    // Este metodo calcula el promedio del estudiante.
    double calculateAverage() {
        return (firstGrade + secondGrade) / 2;
    }

    // Este metodo revisa si el estudiante aprobo.
    boolean hasPassed() {
        return calculateAverage() >= 11;
    }

    // Este metodo muestra la informacion del objeto.
    void showInformation() {
        System.out.println("Student information");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Average: " + calculateAverage());

        if (hasPassed()) {
            System.out.println("Result: Passed");
        } else {
            System.out.println("Result: Failed");
        }
    }
}