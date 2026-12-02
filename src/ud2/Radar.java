package ud2;

import java.util.Scanner;

public class Radar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numCoches = 0;
        int numMultas = 0;
        double velMaximaRegistrada = 0;
        double velMedia = 0;
        double velMediaTodos = 0;

        System.out.println("Radar control de velocidad de tramo");
        System.out.println("------------------------------------");

        System.out.println("Distancia del tramo (km)");
        double distancia = sc.nextDouble();

        System.out.println("Limite Velocidad (km/h)");
        int limiteVelocidad = sc.nextInt();

        System.out.println("Segundos en recorrer (0 o negativo para terminar)");
        double segundos = 1;

        double multaTemeraria = limiteVelocidad * 1.20;
        while (segundos > 0) {
            try {
                segundos = sc.nextDouble();
                if (segundos > 0) {
                    numCoches++;
                    velMedia = distancia / (segundos / 3600);
                    if (velMedia > velMaximaRegistrada) {
                        velMaximaRegistrada = velMedia;
                    }

                    System.out.printf("Velocidad media: %.2f km/h \n ", velMedia);

                    if (velMedia <= limiteVelocidad) {
                        System.out.println("Dentro del limite de velocidad");
                    } else if (velMedia > multaTemeraria) {
                        System.out.printf(
                                "Multa grave por exceso de velocidad. Perdida de puntos. Limite + 20%% : %.2f \n km/h",
                                multaTemeraria);
                        numMultas++;
                    } else if (velMedia > limiteVelocidad) {
                        System.out.println("Multa por exceso de velocidad");
                        numMultas++;
                    }
                    velMediaTodos += velMedia;
                }

            } catch (Exception e) {
                System.out.println("Error en la lectura de datos, vuelve a introducir los segundos");
                sc.nextLine();
            }

        }

        velMediaTodos /= numCoches;
        System.out.println("Estadisticas finales: ");
        System.out.println("----------------------");

        System.out.println("Total de coches controlados: " + numCoches);
        System.out.printf("Velocidad media de todos los coches: %.2f  km/h \n", velMediaTodos);
        System.out.printf("Velocidad maxima registrada: %.2f km/h \n", velMaximaRegistrada);
        System.out.println("Total de multas impuestas: " + numMultas);
        sc.close();
    }

}
