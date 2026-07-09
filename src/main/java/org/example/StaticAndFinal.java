package org.example;

// Esta clase enseña static y final.
public class StaticAndFinal {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("=== Static and Final ===");

        // final crea una constante: un valor que no debe cambiar.
        final double TAX_RATE = 0.18;

        double price = 100;
        double tax = PriceCalculator.calculateTax(price, TAX_RATE);
        double total = PriceCalculator.calculateTotal(price, TAX_RATE);

        System.out.println("Price: " + price);
        System.out.println("Tax rate: " + TAX_RATE);
        System.out.println("Tax: " + tax);
        System.out.println("Total: " + total);
    }
}

class PriceCalculator {
    // static permite usar el metodo sin crear un objeto de PriceCalculator.
    static double calculateTax(double price, double taxRate) {
        return price * taxRate;
    }

    static double calculateTotal(double price, double taxRate) {
        return price + calculateTax(price, taxRate);
    }
}