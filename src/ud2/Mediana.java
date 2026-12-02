package ud2;
public class Mediana {
    public static void main(String[] args) {

        int a = 7, b = 3, c = 5;

        int mediana = ((a >= b && a <= c) || (a >= c && a <= b)) ? a
                : ((b >= a && b <= c) || (b >= c && b <= a)) ? b
                        : c;

        System.out.println("La mediana es: " + mediana);
        
    }
}
