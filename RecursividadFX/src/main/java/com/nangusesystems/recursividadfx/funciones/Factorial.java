package com.nangusesystems.recursividadfx.funciones;

public class Factorial {

    // Caso base: n <= 1 -> 1
    // Caso recursivo: n * calcular(n - 1)
    public static long calcular(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Escribe un número entre 0 y 20");
        }
        if (n <= 1) {
            return 1;
        }
        return n * calcular(n - 1);
    }
}