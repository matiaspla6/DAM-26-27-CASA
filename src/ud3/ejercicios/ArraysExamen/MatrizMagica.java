package ud3.ejercicios.ArraysExamen;

public class MatrizMagica {
    public static void main(String[] args) {
        int[][] magica = {
                { 16, 3, 2, 13 },
                { 5, 10, 11, 8 },
                { 9, 6, 7, 12 },
                { 4, 15, 14, 1 }
        };

        System.out.println(esMatrizMagica(magica));
    }

    static boolean esMatrizMagica(int[][] mat) {
        if (mat == null || mat.length != mat[0].length) {
            return false;
        }
        int sumaObjetivo = 0;
        for (int i = 0; i < mat.length; i++) {
            sumaObjetivo += mat[0][i];
        }

        for (int i = 0; i < mat.length; i++) {
            int sumaColumnas = 0;
            for (int j = 0; j < mat.length; j++) {

                sumaColumnas += mat[j][i];

            }
            if (sumaColumnas != sumaObjetivo) {
                return false;
            }
        }

        for (int i = 0; i < mat.length; i++) {
            int sumaFilas = 0;
            for (int j = 0; j < mat[i].length; j++) {

                sumaFilas += mat[i][j];

            }
            if (sumaFilas != sumaObjetivo) {
                return false;
            }
        }

        return true;
    }
}
