package org.example;
import static org.example.ProdMax.obtProdMax;

public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 3, -2, 4, -5};
        // Esperado: 2*3*(-2)*4*(-5) = 240
        System.out.println("Arreglo {2, 3, -2, 4, -5}: Producto Máximo = " +
                obtProdMax(arr, 0, arr.length - 1));
    }
}