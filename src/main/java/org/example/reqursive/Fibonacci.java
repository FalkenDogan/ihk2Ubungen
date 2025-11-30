package org.example.reqursive;

public class Fibonacci {
    public static int fibonacci(int n) {
        if (n <= 1) return n; // Basisfall
        return fibonacci(n - 1) + fibonacci(n - 2); // Rekursiver Fall
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci(" + n + ") = " + fibonacci(n));
    }
}
