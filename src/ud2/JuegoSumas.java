package ud2;
import java.util.Random;
import java.util.Scanner;

public class JuegoSumas {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Random rnd = new Random();

        int contadorB = 0;
        int contadorM = 0;

        int respuesta;
        int a;
        int b;
        int resultado;
        do {

            a = rnd.nextInt(1, 10 + 1);
            b = rnd.nextInt(1, 10 + 1);
            System.out.println(a + " + " + b);
            System.out.println();

            respuesta = sc.nextInt();
            resultado = a + b;
            if (respuesta == resultado) {
                contadorB++;
            } else {
                contadorM++;
            }

        } while (respuesta == resultado);
        System.out.println("Aciertos: " + contadorB);
        System.out.println("Fallos: " + contadorM);
    }
}
