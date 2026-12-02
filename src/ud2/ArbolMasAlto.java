package ud2;

import java.util.Scanner;

public class ArbolMasAlto {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String nombreArbol = ".";
        int altura = 0;
        String nombreArbolMasAlto = ".";

        int alturaMaxima = altura;

        while (!nombreArbol.isEmpty() && altura != -1) {

            System.out.println("Introduce nombre");
            nombreArbol = sc.nextLine();
            if (!nombreArbol.isEmpty()) {
                System.out.println("Introduce la altura");
                altura = sc.nextInt();
                if (altura != -1) {
                    if (altura > alturaMaxima) {
                        alturaMaxima = altura;
                        nombreArbolMasAlto = nombreArbol;
                    }

                }
                sc.nextLine();
            }

        }
        if (alturaMaxima > 0) {
            System.out.println(
                    "El arbor con nombre: " + nombreArbolMasAlto + " y de altura: " + alturaMaxima + " es el mas alto");
        } else {
            System.out.println("No se han detectado arboles");
        }
        sc.close();
    }

}
