package com.driver;

public class Main {

    // Task 1: Create a static inner class Product inside Main class
    // (Marked 'static' so it can be instantiated directly inside the static main method)
    static class Product {

        // Task 3: Method taking two integers
        public int product(int x, int y) {
            return x * y;
        }

        // Task 4: Overloaded method taking three integers
        public int product(int x, int y, int z) {
            return x * y * z;
        }

        // Task 5: Overloaded method taking two doubles
        public double product(double x, double y) {
            return x * y;
        }
    }

    public static void main(String[] args) {
        // Task 2: Create an object of Product in main function called p
        Product p = new Product();

        // Task 3 call:
        int result1 = p.product(4, 5);
        System.out.println("Product of 2 integers (4, 5): " + result1);

        // Task 4 call:
        int result2 = p.product(2, 3, 4);
        System.out.println("Product of 3 integers (2, 3, 4): " + result2);

        // Task 5 call:
        double result3 = p.product(2.5, 4.0);
        System.out.println("Product of 2 doubles (2.5, 4.0): " + result3);
    }
}
