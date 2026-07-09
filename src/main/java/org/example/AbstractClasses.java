package org.example;

import java.util.Scanner;

// Esta clase enseña clases abstractas.
// Una clase abstracta sirve como base, pero no se usa directamente para crear objetos.
public class AbstractClasses {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Abstract Classes ===");
        System.out.println("1. Dog");
        System.out.println("2. Cat");
        System.out.print("Choose animal: ");

        int option = scanner.nextInt();
        scanner.nextLine();

        StudyAnimal animal;

        if (option == 1) {
            animal = new StudyDog("Firulais");
        } else if (option == 2) {
            animal = new StudyCat("Michi");
        } else {
            System.out.println("Invalid animal.");
            return;
        }

        animal.showName();
        animal.makeSound();
    }
}

abstract class StudyAnimal {
    private String name;

    StudyAnimal(String name) {
        this.name = name;
    }

    void showName() {
        System.out.println("Name: " + name);
    }

    // Un metodo abstracto no tiene cuerpo.
    // Las clases hijas estan obligadas a completarlo.
    abstract void makeSound();
}

class StudyDog extends StudyAnimal {
    StudyDog(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println("Sound: Woof");
    }
}

class StudyCat extends StudyAnimal {
    StudyCat(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println("Sound: Meow");
    }
}