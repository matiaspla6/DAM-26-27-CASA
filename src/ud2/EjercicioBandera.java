package ud2;

import java.util.Scanner;

public class EjercicioBandera {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean haySuspensos = false;
        for (int i = 0; i < 5; i++) {
            int nota = sc.nextInt();
            if (nota < 5) {
                haySuspensos = true;
            }
        }
        if(haySuspensos){
            System.out.println("Hay suspensos");
        }else{
            System.out.println("Todos aprobados");
        }

    }
}
