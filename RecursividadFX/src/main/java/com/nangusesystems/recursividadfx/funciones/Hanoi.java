package com.nangusesystems.recursividadfx.funciones;

import java.util.ArrayList;
import java.util.List;

public class Hanoi {

    // Devuelve la lista de movimientos para pasar n discos de A a C usando B
    public static List<String> resolver(int n) {
        if (n < 1 || n > 10) {
            throw new IllegalArgumentException("Escribe de 1 a 10 discos");
        }
        List<String> movimientos = new ArrayList<>();
        mover(n, "A", "C", "B", movimientos);
        return movimientos;
    }

    // Caso base: n == 0 (no hay nada que mover)
    // Caso recursivo:
    //   1) mover n-1 discos de origen a auxiliar
    //   2) mover el disco n de origen a destino
    //   3) mover n-1 discos de auxiliar a destino
    private static void mover(int n, String origen, String destino,
                              String auxiliar, List<String> movimientos) {
        if (n == 0) {
            return;
        }
        mover(n - 1, origen, auxiliar, destino, movimientos);
        movimientos.add("Mover disco " + n + " de " + origen + " a " + destino);
        mover(n - 1, auxiliar, destino, origen, movimientos);
    }
}