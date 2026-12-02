package ud3.ejercicios.ArraysExamen;

import java.util.Arrays;

public class Invertir {
    public static void main(String[] args) {
        int t[] = { 1, 2, 3, 4 ,5};
        invertir(t);
        System.out.println(Arrays.toString(t));
    }

    public static void invertir(int[] t) {
        for (int i = 0; i < t.length/2; i++) {
            int aux = t[i];
            int opuesto = t.length - 1 - i;

            t[i] = t[opuesto];
            t[opuesto] = aux;

        }

    }
}
