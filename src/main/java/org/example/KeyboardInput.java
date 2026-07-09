package org.example;

import java.util.Scanner;

// Esta clase enseña como pedir datos al usuario usando Scanner.
public class KeyboardInput {
    public static void main(String[] args) {
        // Creamos un Scanner para leer datos desde la consola.
        Scanner scanner = new Scanner(System.in);

        // Ejecutamos la leccion y le pasamos el Scanner.
        run(scanner);

        // Cerramos el Scanner al terminar.
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.println("=== Keyboard Input ===");

        // print muestra texto sin saltar de linea, para que el usuario escriba al costado.
        System.out.print("Enter your name: ");

        // nextLine lee una linea completa de texto.
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");

        // nextInt lee un numero entero.
        int age = scanner.nextInt();

        // Despues de nextInt usamos nextLine para limpiar el salto de linea pendiente.
        scanner.nextLine();

        // Mostramos los datos ingresados por el usuario.
        System.out.println("Hello, " + name + ". You are " + age + " years old.");
    }
}