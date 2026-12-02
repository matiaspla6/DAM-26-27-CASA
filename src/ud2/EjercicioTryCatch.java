package ud2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class EjercicioTryCatch {
public static void main(String[] args) {
    

Scanner sc = new Scanner(System.in);


try{

System.out.println("Numero");
int num = sc.nextInt();
System.out.println("El doble de " + num + " es " + num * 2);
}catch(InputMismatchException e){
    System.out.println("Esto no es un numero");
}





}
}
