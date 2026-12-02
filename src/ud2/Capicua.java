package ud2;

public class Capicua {
    public static void main(String[] args) {

        System.out.println(esCapicua(78587));
        System.out.println(esCapicua(3343));

        System.out.println(esCapicua(786587));

        System.out.println(esCapicua(111));

    }

    public static boolean esCapicua(long n) {

        String num = String.valueOf(n);
        for (int i = 0; i < num.length(); i++) {

            if (num.charAt(i) != num.charAt(num.length() - 1 - i)) {
                return false;
            }
        }

        return true;
    }

}
