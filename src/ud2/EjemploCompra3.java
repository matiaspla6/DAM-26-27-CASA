package ud2;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class EjemploCompra3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el precio del producto");
        double precio = sc.nextDouble();
        System.out.println("Introduce el numero de unidades");
        int unidades = sc.nextInt();
        double resultado = precio * unidades;

        System.out.printf("El precio será de %.2f euros", resultado);
        System.out.println();
        System.out.println(LocalDateTime.now());

    }
}
