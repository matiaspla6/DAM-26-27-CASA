package ud2;

import java.util.Scanner;

public class LecturaAdelantadaMasBandera {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int media = 0;

        int suspensos = 0;
        int contador = 0;
        boolean haySuspenso = false;
        System.out.println("Introduce nota");
        int nota = sc.nextInt();

        while (nota != -1) {
            contador++;
            media += nota;
            if (nota < 5) {
                haySuspenso = true;
            }

            System.out.println("Introduce nota");
            nota = sc.nextInt();
        }

        if (contador > 0) {
            System.out.println("Media: " + media / contador);
        }

        if (haySuspenso) {
            System.out.println("Hay suspensos");
        }
        if (contador == 0) {
            System.out.println("No se introdujo ninguna nota");
        }

    }
}
