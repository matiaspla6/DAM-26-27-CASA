package ud2;
public class NumDivisoresPrimos {
    public static void main(String[] args) {
        int numero = 12;
        System.out.println("La cantidad de primos divisores de " + numero + " es: " + numDivisoresPrimos(numero));
    }

    public static int numDivisoresPrimos(int n) {
        int contador = 0;

        for (int i = 2; i <= n; i++) {
            if (n % i == 0) {
                boolean primo = true;

                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        primo = false;
                        break;
                    }
                }

                if (primo) {
                    contador++;
                }
            }
        }

        return contador;

    }

}
