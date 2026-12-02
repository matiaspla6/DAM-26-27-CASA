package ud2;

public class Supermercado {
    public static void main(String[] args) {

        double euros = 6.38;

        int cantidad = 15;

        int importePagado = 100;

        double centimos = (euros * 100) * cantidad;
        System.out.println(centimos);
        System.out.println(5000 / 50);

    
            double billetes50 = (int) (centimos / 5000);
            double centimosSobran = centimos % 5000;
            System.out.println("Billetes 50: " + billetes50);

            double billetes20 = (int) (centimosSobran / 2000);
            centimosSobran = centimosSobran % 2000;
            System.out.println("Billetes 20: " + billetes20);

            double billetes10 = (int) (centimosSobran / 1000);
            centimosSobran = centimosSobran % 1000;
            System.out.println("Billetes 10: " + billetes10);

            double billetes5 = (int)(centimosSobran / 500);
            centimosSobran = centimosSobran % 500;
            System.out.println("Billetes 5: " + billetes5);

            double moneda2 = (int)(centimosSobran / 200);
            centimosSobran = centimosSobran % 200;
            System.out.println("Moneadas de 2: " + moneda2);

            double moneda1 = (int)(centimosSobran / 100);
            centimosSobran = centimosSobran % 100;
            System.out.println("Monedas de 1: " + moneda1);

            double centimos50 = (int) (centimosSobran / 50);
            centimosSobran = centimosSobran % 50;
            System.out.println("Monedas de 50 cent: " + centimos50);

            double centimos10 = (int) (centimosSobran / 10);
            centimosSobran = centimosSobran % 10;
            System.out.println("Monedas de 10 cent: " + centimos10);

            double centimos5 = (int)(centimosSobran / 5);
            centimosSobran = centimosSobran % 5;
            System.out.println("Monedas de 5 cent: " + centimos5);

            double centimos2 = (int)(centimosSobran / 2);
            centimosSobran = centimosSobran % 2;
            System.out.println("Monedas de 2 cent: " + centimos2);

            double centimos1 = (int)(centimosSobran / 1);
            centimosSobran = centimosSobran % 1;
            System.out.println("Monedas de 1 cent: " + centimos1);


        

    }
}