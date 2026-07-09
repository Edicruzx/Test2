package org.example;

// Esta clase enseña arrays.
// Un array guarda varios valores del mismo tipo en una sola variable.
public class ArraysLesson {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("=== Arrays ===");

        // Este array guarda 5 notas.
        double[] grades = {15.5, 18.0, 13.5, 16.0, 20.0};

        // length devuelve la cantidad de elementos del array.
        System.out.println("Number of grades: " + grades.length);

        double sum = 0;

        // for recorre el array desde la posicion 0 hasta la ultima posicion.
        for (int index = 0; index < grades.length; index++) {
            System.out.println("Grade " + index + ": " + grades[index]);
            sum = sum + grades[index];
        }

        double average = sum / grades.length;
        System.out.println("Average: " + average);
    }
}