package org.example;

public class Main {
    public static void main(String[] args) {
        int[] A = {-9, 3, 5, -2, 9, -7, 4, 8, 6};
        int maxProducto = Integer.MIN_VALUE;
        int num1 = 0, num2 = 0;

        for (int i = 0; i < A.length; i++) {
            for (int j = i + 1; j < A.length; j++) {
                int producto = A[i] * A[j];
                if (producto > maxProducto) {
                    maxProducto = producto;
                    num1 = A[i];
                    num2 = A[j];
                }
            }
        }

        System.out.println("El producto máximo es: " + maxProducto);
        System.out.println("Los números que lo generan son: " + num1 + " y " + num2);
    }
}