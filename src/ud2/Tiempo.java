package ud2;

import java.time.LocalTime;
import java.util.Scanner;

public class Tiempo {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);    

long a =System.currentTimeMillis();




sc.nextLine();
long b = System.currentTimeMillis();


System.out.println((b-a )/ 1000);
}
}
