package ud2;

import java.util.Scanner;

public class EjercicioLecturaAdelantada {
    public static void main(String[] args) {

        int suma = 0;
        int contador = 0;

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        while (num != 0) {
            contador++;

            suma += num;

            num = sc.nextInt();

        }
        System.out.println(suma);
        System.out.println(contador);
    }

}