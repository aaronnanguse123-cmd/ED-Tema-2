package com.nangusesystems.recursividadfx.funciones;

import java.util.HashMap;
import java.util.Map;

public class Fibonacci {

    // Cuenta cuántas veces se llamó al método, para comparar eficiencia
    public static long llamadas = 0;

    // Caso base: n <= 1 -> n
    // Caso recursivo: calcular(n - 1) + calcular(n - 2)
    public static long calcular(int n) {
        if (n < 0 || n > 40) {
            throw new IllegalArgumentException("Escribe un número entre 0 y 40");
        }
        llamadas++;
        if (n <= 1) {
            return n;
        }
        return calcular(n - 1) + calcular(n - 2);
    }

    // Misma idea, pero guarda los resultados ya calculados (memoización)
    public static long calcularMemo(int n) {
        if (n < 0 || n > 90) {
            throw new IllegalArgumentException("Escribe un número entre 0 y 90");
        }
        return calcularMemo(n, new HashMap<>());
    }

    private static long calcularMemo(int n, Map<Integer, Long> memo) {
        llamadas++;
        if (n <= 1) {
            return n;
        }
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        long resultado = calcularMemo(n - 1, memo) + calcularMemo(n - 2, memo);
        memo.put(n, resultado);
        return resultado;
    }

    public static void reiniciarContador() {
        llamadas = 0;
    }
}