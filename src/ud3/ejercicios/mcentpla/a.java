package ud3.ejercicios.mcentpla;

import java.util.Arrays;

public class a {
    public static void main(String[] args) {

        int a[] = { 1, 2, 3, 4, 3 };

        // int tAux[] = quitar(a, 2);
        // System.out.println(Arrays.toString(tAux));

        int t1[] = { 1, 2, 3 };

        int t2[] = t1;

        System.out.println(Arrays.toString(t2));

        modificar(t2);
        System.out.println(Arrays.toString(t2));

        System.out.println(Arrays.toString(sinDuplicados(a)));
        int b[] = unir(a, t1);
        System.out.println(Arrays.toString(b));
    }

    static void modificar(int[] x) {
        x[0] = 99;
    }

    static int[] quitar(int[] carrito, int codigo) {
        int posNueva = 0;
        if (Arrays.binarySearch(carrito, codigo) < 0) {
            return carrito;
        }

        int tAux[] = new int[carrito.length - 1];
        for (int i = 0; i < carrito.length; i++) {
            if (carrito[i] != codigo) {
                tAux[posNueva] = carrito[i];
                posNueva++;
            }
        }
        return tAux;
    }

    static int[] sinDuplicados(int[] t) {

        int pos = 0;
        int unicos = 0;
        int tAux[] = new int[t.length];

        for (int i = 0; i < tAux.length; i++) {
            if (esUnico(t, t[i])) {

                tAux[pos] = t[i];
                unicos++;
                pos++;
            }

        }
        tAux = Arrays.copyOf(tAux, unicos);
        return tAux;

    }

    static boolean esUnico(int[] t, int valor) {

        int unicos = 0;
        for (int i : t) {
            if (i == valor) {
                unicos++;
            }
        }

        if (unicos == 1) {
            return true;
        }

        return false;
    }

    static int[] unir(int[] c1, int[] c2) {

        int tAux[] = new int[c1.length + c2.length];

        for (int i = 0; i < c1.length; i++) {
            tAux[i] = c1[i];
        }
        for (int i = 0; i < c2.length; i++) {
            tAux[c1.length + i] = c2[i];
        }

        return tAux;
    }
}
