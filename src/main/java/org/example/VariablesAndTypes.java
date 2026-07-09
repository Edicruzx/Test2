package org.example;

// Esta clase enseña los tipos de datos basicos en Java.
public class VariablesAndTypes {
    public static void main(String[] args) {
        // main permite ejecutar esta leccion directamente desde IntelliJ.
        run();
    }

    public static void run() {
        // Una variable guarda un valor para usarlo despues.

        // String guarda texto.
        String name = "Edicr";

        // int guarda numeros enteros, sin decimales.
        int age = 18;

        // double guarda numeros con decimales.
        double average = 15.8;

        // boolean guarda solo true o false.
        boolean isLearningJava = true;

        // println muestra informacion en la consola y luego salta a la siguiente linea.
        System.out.println("=== Variables and Types ===");
        System.out.println("String name: " + name);
        System.out.println("int age: " + age);
        System.out.println("double average: " + average);
        System.out.println("boolean isLearningJava: " + isLearningJava);
    }
}