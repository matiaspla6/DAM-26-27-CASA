package ud2;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        int cantidad = 10;
        double precio = 2.5;

        final double IVA = 0.21;

        double precioExtra = precio * IVA;

        double precioFinal = precioExtra + precio;

        System.out.println("La cantidad total es de : " + precioFinal * cantidad + " euros");

    }
}
