package org.example;

import java.util.Scanner;

// Esta es la clase principal del proyecto.
// Desde aqui puedes elegir que leccion quieres repasar.
public class Main {
    public static void main(String[] args) {
        // Scanner permite leer datos escritos por el usuario en la consola.
        Scanner scanner = new Scanner(System.in);

        // Esta variable controla si el menu sigue activo o si el programa termina.
        boolean isRunning = true;

        // while repite el menu mientras isRunning sea true.
        while (isRunning) {
            System.out.println();
            System.out.println("=== Java Study Menu ===");
            System.out.println("1. Variables and types");
            System.out.println("2. Keyboard input");
            System.out.println("3. Basic operations");
            System.out.println("4. Conditionals");
            System.out.println("5. Loops");
            System.out.println("6. Methods");
            System.out.println("7. Classes and objects");
            System.out.println("8. Encapsulation");
            System.out.println("9. Inheritance");
            System.out.println("10. Polymorphism");
            System.out.println("11. Arrays");
            System.out.println("12. ArrayList");
            System.out.println("13. String methods");
            System.out.println("14. Exceptions");
            System.out.println("15. Interfaces");
            System.out.println("16. Abstract classes");
            System.out.println("17. Enums");
            System.out.println("18. Static and final");
            System.out.println("0. Exit");
            System.out.print("Choose a lesson: ");

            // nextInt lee un numero entero escrito por el usuario.
            int option = scanner.nextInt();

            // Esta linea limpia el salto de linea que queda despues de nextInt.
            scanner.nextLine();

            System.out.println();

            // switch ejecuta un bloque diferente segun la opcion elegida.
            switch (option) {
                case 1:
                    VariablesAndTypes.run();
                    break;
                case 2:
                    KeyboardInput.run(scanner);
                    break;
                case 3:
                    BasicOperations.run(scanner);
                    break;
                case 4:
                    Conditionals.run(scanner);
                    break;
                case 5:
                    Loops.run(scanner);
                    break;
                case 6:
                    Methods.run(scanner);
                    break;
                case 7:
                    ClassesAndObjects.run(scanner);
                    break;
                case 8:
                    Encapsulation.run(scanner);
                    break;
                case 9:
                    Inheritance.run(scanner);
                    break;
                case 10:
                    Polymorphism.run(scanner);
                    break;
                case 11:
                    ArraysLesson.run();
                    break;
                case 12:
                    ArrayListLesson.run(scanner);
                    break;
                case 13:
                    StringMethods.run(scanner);
                    break;
                case 14:
                    ExceptionsLesson.run(scanner);
                    break;
                case 15:
                    InterfacesLesson.run(scanner);
                    break;
                case 16:
                    AbstractClasses.run(scanner);
                    break;
                case 17:
                    EnumsLesson.run(scanner);
                    break;
                case 18:
                    StaticAndFinal.run();
                    break;
                case 0:
                    isRunning = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
                    break;
            }
        }

        // close libera el Scanner cuando ya no se usara mas.
        scanner.close();
    }
}