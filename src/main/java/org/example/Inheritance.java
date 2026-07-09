package org.example;

import java.util.Scanner;

// Esta clase enseña herencia.
// Herencia significa que una clase hija puede reutilizar codigo de una clase padre.
public class Inheritance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Inheritance ===");

        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();

        System.out.print("Enter employee salary: ");
        double salary = scanner.nextDouble();

        System.out.print("Enter team size: ");
        int teamSize = scanner.nextInt();
        scanner.nextLine();

        // Manager hereda de Employee.
        // Por eso un Manager tiene name y salary, pero tambien tiene teamSize.
        Manager manager = new Manager(name, salary, teamSize);

        System.out.println();
        manager.showInformation();
    }
}

// Employee es la clase padre.
// Contiene datos y metodos comunes para empleados.
class Employee {
    private String name;
    private double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    String getName() {
        return name;
    }

    double getSalary() {
        return salary;
    }

    // Este metodo puede ser usado por Employee o cambiado por una clase hija.
    void showInformation() {
        System.out.println("Employee name: " + name);
        System.out.println("Salary: " + salary);
    }
}

// Manager es la clase hija.
// extends significa que Manager hereda de Employee.
class Manager extends Employee {
    private int teamSize;

    Manager(String name, double salary, int teamSize) {
        // super llama al constructor de la clase padre Employee.
        super(name, salary);
        this.teamSize = teamSize;
    }

    int getTeamSize() {
        return teamSize;
    }

    // @Override indica que estamos reemplazando un metodo heredado.
    // El metodo se llama igual, pero ahora muestra informacion extra de Manager.
    @Override
    void showInformation() {
        System.out.println("Manager name: " + getName());
        System.out.println("Salary: " + getSalary());
        System.out.println("Team size: " + teamSize);
    }
}