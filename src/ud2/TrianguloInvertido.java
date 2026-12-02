package ud2;

public class TrianguloInvertido {
    public static void main(String[] args) {

        int n = 6;
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n - i ; j++) {
                System.out.print(" ");

            }
            for (int j2 = 0; j2 < i; j2++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n - i; j++) {
                System.out.print("*");
            }
            for (int j = 0; j < n; j++) {
                System.out.print(" ");
            }

            System.out.println();
        }

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < n - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
