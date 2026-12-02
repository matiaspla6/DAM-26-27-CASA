package ud2;

public class SumaDescendente {
    public static void main(String[] args) {

        int total = sumaDescendente(12345);


        System.out.println(total);

        System.out.println(sumaDescendente2(12345));
    }

    private static int sumaDescendente(int numero) {

        int total = numero;
        int divisor = 10;

        for (int i = 1; i < String.valueOf(numero).length(); i++) {
            int unidades = numero % divisor;
            total += unidades;
            divisor *= 10;

        }
        return total;
    }


    private static long sumaDescendente2(int numero) {
    long total = 0;
    long divisor = 10;
    while (divisor / 10 <= numero) {
        total += numero % divisor;
        divisor *= 10;
    }
    return total;

    
}
}
