package ud2;

public class MinutosTranscurridos {
    public static void main(String[] args) {

        System.out.println(minutosTranscurridos(13, 20, 10, 10));
        System.out.println(minutosTranscurridos(13, 10, 10, 20));

        System.out.println(minutosTranscurridos(10, 10, 13, 20));

        System.out.println(minutosTranscurridos(11, 20, 10, 10));

        System.out.println(minutosTranscurridos(11, 10, 10, 20));

        System.out.println(minutosTranscurridos(10, 10, 11, 20));
        System.out.println(minutosTranscurridos(24, 10, 10, 20));
        System.out.println(minutosTranscurridos(10, 10, 24, 20)

        );
    }

    static int minutosTranscurridos(int horaA, int minutoA, int horaB, int minutoB) {
        int minutosHora;
        int minutosRestantes;
        int tiempoTotal;
        if (horaA >= 0 && horaA <= 23 && minutoA >= 0 && minutoA <= 59 && horaB >= 0 && horaB <= 23 && minutoB >= 0
                && minutoB <= 59) {

            minutosHora = (horaA - horaB) * 60;
            minutosRestantes = minutoA - minutoB;
            tiempoTotal = minutosHora + minutosRestantes;

        } else {
            return -1;
        }

        return Math.abs(tiempoTotal);
    }

}
