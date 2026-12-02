package ud2;

public class EjCopiaValor {
    
public static void modificar(int numero) {
    numero = 99; // Solo modifica su copia local
}

public static void main(String[] args) {
    int x = 5;
    modificar(x);
    System.out.println(x); // Sigue imprimiendo 5
}
}
