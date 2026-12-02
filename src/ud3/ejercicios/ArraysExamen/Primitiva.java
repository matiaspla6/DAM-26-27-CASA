package ud3.ejercicios.ArraysExamen;

import java.util.Arrays;

public class Primitiva {
    public static void main(String[] args) {
        int ganadora[] = { 11, 15, 16, 20, 21 };
        int apuesta[] = { 12, 15, 23, 20, 11 };

        System.out.println(numAciertos(apuesta, ganadora));
    }

    static int numAciertos(int[] apuesta, int[] ganadora) {

        int aciertos = 0;

        for (int i = 0; i < ganadora.length; i++) {
            if (Arrays.binarySearch(ganadora, apuesta[i]) >= 0) {
                aciertos++;

            }
        }
        return aciertos;
    }
}
