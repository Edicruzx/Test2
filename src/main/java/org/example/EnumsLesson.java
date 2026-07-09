package org.example;

import java.util.Scanner;

// Esta clase enseña enum.
// Un enum representa un grupo fijo de opciones.
public class EnumsLesson {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Enums ===");
        System.out.println("Available levels: BASIC, INTERMEDIATE, ADVANCED");
        System.out.print("Enter your level: ");

        String text = scanner.nextLine().toUpperCase();

        try {
            StudyLevel level = StudyLevel.valueOf(text);
            showLevelMessage(level);
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid level.");
        }
    }

    static void showLevelMessage(StudyLevel level) {
        switch (level) {
            case BASIC:
                System.out.println("You are learning the foundations.");
                break;
            case INTERMEDIATE:
                System.out.println("You are ready to build bigger programs.");
                break;
            case ADVANCED:
                System.out.println("You are studying advanced Java concepts.");
                break;
            default:
                System.out.println("Unknown level.");
                break;
        }
    }
}

enum StudyLevel {
    BASIC,
    INTERMEDIATE,
    ADVANCED
}