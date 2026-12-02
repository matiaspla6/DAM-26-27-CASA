package ud3.ejercicios.ArraysExamen;

import java.util.Arrays;

public class eliminarPorPosiciones {
    public static void main(String[] args) {

        int t[] = { 1, 2, 3, 4, 5, 6 };
        t = eliminarPorPosicion(t, 4);
        System.out.println(Arrays.toString(t));
    }

    static int[] eliminarPorPosicion(int[] t, int pos) {
        if (t == null || pos < 0 || pos >= t.length) {
            return Arrays.copyOf(t, t.length);

        }
        int[] tAux = new int[t.length - 1];

        for (int i = 0; i < pos; i++) {
            tAux[i] = t[i];

        }
        for (int i = pos; i < tAux.length; i++) {
            tAux[i] = t[i + 1];
        }
        return tAux;
    }
}
