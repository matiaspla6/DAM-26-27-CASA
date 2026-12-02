package ud3.ejercicios;

import java.util.Arrays;

public class Carrito {

    public static boolean contiene(int[] carrito, int codigo) {
        if (Arrays.binarySearch(carrito, codigo) >= 0) {
            return true;
        }
        return false;
    }

    public static int[] anadir(int[] carrito, int codigo) {

        for (int i : carrito) {
            if (i == codigo) {
                return carrito;
            }
        }
        int tAux[] = Arrays.copyOf(carrito, carrito.length + 1);
        tAux[tAux.length - 1] = codigo;

        return tAux;
    }

    public static int[] quitar(int[] carrito, int codigo) {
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

    public static int[] sinDuplicados(int[] t) {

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

     public static int[] unir(int[] c1, int[] c2) {

        int tAux[] = new int[c1.length + c2.length];

        for (int i = 0; i < c1.length; i++) {
            tAux[i] = c1[i];
        }
        for (int i = 0; i < c2.length; i++) {
            tAux[c1.length + i] = c2[i];
        }

        return tAux;
    }

    public static int[] comunes(int[] c1, int[] c2) {
        return new int[0];
    }

    static void imprimir(int[] t) {
        for (int e : t)
            System.out.print(e + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] carrito = { 7, 3, 9 };
        carrito = anadir(carrito, 5);
        imprimir(carrito);
        carrito = quitar(carrito, 3);
        imprimir(carrito);

    }

}
