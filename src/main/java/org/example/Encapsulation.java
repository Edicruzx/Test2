package org.example;

import java.util.Scanner;

// Esta clase enseña encapsulamiento.
// Encapsular significa proteger los atributos de una clase usando private.
public class Encapsulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Encapsulation ===");

        System.out.print("Enter account owner: ");
        String owner = scanner.nextLine();

        System.out.print("Enter initial balance: ");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine();

        // Creamos un objeto BankAccount.
        // Sus atributos estan protegidos, por eso usamos metodos para trabajar con ellos.
        BankAccount account = new BankAccount(owner, initialBalance);

        System.out.println();
        account.showInformation();

        System.out.print("Enter deposit amount: ");
        double depositAmount = scanner.nextDouble();
        scanner.nextLine();

        // No cambiamos el balance directamente.
        // Usamos deposit para controlar que el monto sea valido.
        account.deposit(depositAmount);

        System.out.println();
        account.showInformation();
    }
}

// Esta clase representa una cuenta bancaria simple.
class BankAccount {
    // private significa que estos atributos solo se pueden usar dentro de esta clase.
    private String owner;
    private double balance;

    // El constructor recibe datos iniciales para crear la cuenta.
    BankAccount(String owner, double balance) {
        this.owner = owner;
        setBalance(balance);
    }

    // getOwner devuelve el valor del atributo owner.
    String getOwner() {
        return owner;
    }

    // setOwner permite cambiar owner de forma controlada.
    void setOwner(String owner) {
        this.owner = owner;
    }

    // getBalance devuelve el balance actual.
    double getBalance() {
        return balance;
    }

    // setBalance protege el balance para que no empiece con un valor negativo.
    void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // deposit aumenta el balance solo si el monto es mayor que cero.
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit completed.");
        } else {
            System.out.println("Deposit amount must be greater than zero.");
        }
    }

    // Este metodo muestra los datos de la cuenta.
    void showInformation() {
        System.out.println("Account owner: " + getOwner());
        System.out.println("Balance: " + getBalance());
    }
}