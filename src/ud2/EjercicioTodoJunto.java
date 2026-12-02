package ud2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioTodoJunto {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int validos = 0;
        boolean hayNegativos = false;
        int numero = 0;

        boolean esCorrecto = false;

        while (!esCorrecto) {

            try {
                System.out.println("Introduce un numero");
                numero = sc.nextInt();
                if (numero == 0) {
                    esCorrecto = true;

                } else {
                    validos++;
                }
                if (numero < 0) {
                    hayNegativos = true;
                }

            } catch (InputMismatchException e) {
                System.out.println("Error en la introduccion");
                sc.next();
            }

        }

        System.out.println("Numeros validos: " + validos);
        if (hayNegativos) {
            System.out.println("Hay negativos");
        }
    }
}
