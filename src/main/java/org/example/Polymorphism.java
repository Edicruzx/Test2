package org.example;

import java.util.Scanner;

// Esta clase enseña polimorfismo.
// Polimorfismo significa que un mismo metodo puede comportarse de formas distintas.
public class Polymorphism {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Polymorphism ===");
        System.out.println("1. Cash payment");
        System.out.println("2. Card payment");
        System.out.println("3. Transfer payment");
        System.out.print("Choose payment type: ");

        int option = scanner.nextInt();

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        // Esta variable es de tipo Payment, que es la clase padre.
        // Pero puede guardar objetos de sus clases hijas.
        Payment payment;

        if (option == 1) {
            payment = new CashPayment(amount);
        } else if (option == 2) {
            payment = new CardPayment(amount);
        } else if (option == 3) {
            payment = new TransferPayment(amount);
        } else {
            System.out.println("Invalid payment type.");
            return;
        }

        System.out.println();

        // Aqui ocurre el polimorfismo.
        // Java ejecuta el processPayment de la clase hija correspondiente.
        payment.processPayment();
    }
}

// Payment es la clase padre.
// Define lo que todos los pagos tienen en comun.
class Payment {
    private double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    double getAmount() {
        return amount;
    }

    // Este metodo sera reemplazado por las clases hijas.
    void processPayment() {
        System.out.println("Processing generic payment: " + amount);
    }
}

// CashPayment es una clase hija de Payment.
class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }

    // Cada clase hija puede tener su propia version del metodo.
    @Override
    void processPayment() {
        System.out.println("Cash payment completed: " + getAmount());
    }
}

// CardPayment es otra clase hija de Payment.
class CardPayment extends Payment {
    CardPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Card payment completed: " + getAmount());
        System.out.println("A card confirmation code was generated.");
    }
}

// TransferPayment tambien hereda de Payment.
class TransferPayment extends Payment {
    TransferPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Transfer payment completed: " + getAmount());
        System.out.println("A bank transfer receipt was generated.");
    }
}