package org.example;

import java.util.Scanner;

// Esta clase enseña interfaces.
// Una interface define acciones que otras clases deben cumplir.
public class InterfacesLesson {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Interfaces ===");
        System.out.println("1. Email notification");
        System.out.println("2. SMS notification");
        System.out.print("Choose notification type: ");

        int option = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter message: ");
        String message = scanner.nextLine();

        Notifier notifier;

        if (option == 1) {
            notifier = new EmailNotifier();
        } else if (option == 2) {
            notifier = new SmsNotifier();
        } else {
            System.out.println("Invalid notification type.");
            return;
        }

        notifier.send(message);
    }
}

// Una interface no guarda la logica completa.
// Solo dice que las clases deben tener un metodo send.
interface Notifier {
    void send(String message);
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending email: " + message);
    }
}

class SmsNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}