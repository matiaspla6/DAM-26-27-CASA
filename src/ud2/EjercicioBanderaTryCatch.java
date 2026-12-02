package ud2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioBanderaTryCatch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int edad = 0;

        boolean esValido = false;
        while (!esValido ) {
            try {
                System.out.println("Introduce una edad");
                edad = sc.nextInt();
                if (edad < 120 && edad > 0) {

                    esValido = true;
                }

            } catch (InputMismatchException e) {
                System.out.println("Error de introduccion. Vuelve a intentarlo. Debe ser entre 0 y 120");
                sc.next();
            }

        }
        System.out.println(edad);
        sc.close();
    }
}
