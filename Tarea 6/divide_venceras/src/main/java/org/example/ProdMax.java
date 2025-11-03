package org.example;
public class ProdMax {
        private static long prodMaxCruz(int[] A, int ini, int mit, int fin) {
            long prodActIzq = 1;
            long maxProdIzq = Long.MIN_VALUE;
            long minProdIzq = Long.MAX_VALUE;

            for (int i = mit; i >= ini; i--) {
                prodActIzq *= A[i];
                maxProdIzq = Math.max(maxProdIzq, prodActIzq);
                minProdIzq = Math.min(minProdIzq, prodActIzq);
            }

            long prodActDer = 1;
            long maxProdDer = Long.MIN_VALUE;
            long minProdDer = Long.MAX_VALUE;

            for (int i = mit + 1; i <= fin; i++) {
                prodActDer *= A[i];
                maxProdDer = Math.max(maxProdDer, prodActDer);
                minProdDer = Math.min(minProdDer, prodActDer);
            }

            long max_max = maxProdIzq * maxProdDer;
            long min_min = minProdIzq * minProdDer;

            return Math.max(max_max, min_min);
        }

        public static long obtProdMax(int[] A, int ini, int fin) {

            if (ini == fin) {
                return A[ini];
            }

            int mit = ini + (fin - ini) / 2;

            long prodMaxIzq = obtProdMax(A, ini, mit);
            long prodMaxDer = obtProdMax(A, mit + 1, fin);

            long prodMaxCruzado = prodMaxCruz(A, ini, mit, fin);

            return Math.max(Math.max(prodMaxIzq, prodMaxDer), prodMaxCruzado);
        }
}
