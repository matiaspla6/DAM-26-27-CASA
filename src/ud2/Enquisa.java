package ud2;

import java.security.DrbgParameters.Reseed;
import java.util.Scanner;

public class Enquisa {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int interesado = 0;
        int noInteresado = 0;
        int encuestas = 0;

        int ciberSeguridad = 0;
        int videojuegos = 0;
        int ia = 0;

        int mañana = 0;
        int tarde = 0;
        int indiferente = 0;

        // Informacion
        System.out.println("Te ayudamos a elegir Ciclo Formativo entre los siguientes");
        System.out.println("1. Ciberseguridade en contornos das tecnoloxías da información");
        System.out.println("2. Desenvolvemento de videoxogos e realidade virtual");
        System.out.println("3. Intelixencia artificial e big data");
        System.out.println();

        int respuesta1 = 0;
        int respuesta2 = 0;
        int respuesta3 = 0;

        do {
            System.out.println(
                    "Cando remates o ciclo superior, estarías interesad@ en continuar formándote no IES Chan do Monte facendo un Curso de Especialización?");
            try {
                System.out.println("1. SI | 2. NO | -1 Para terminar");
                respuesta1 = sc.nextInt();

                if (respuesta1 != -1) {
                    if (respuesta1 != 1 && respuesta1 != 2) {
                        System.out.println("Error, vuelve a intentarlo");
                        respuesta1 = sc.nextInt();
                    }

                    if (respuesta1 == 2) {
                        noInteresado++;
                        encuestas++;
                        System.out.println("Hasta la próxima !!");
                    } else if (respuesta1 == 1) {
                        interesado++;
                        encuestas++;
                        System.out.println("Cual de los ciclos te interesa? ");
                        System.out.println("1. Ciberseguridad | 2. Videojuegos | 3. IA");
                        System.out.println("-------------------------------------------");
                        respuesta2 = sc.nextInt();

                        switch (respuesta2) {
                            case 1:
                                ciberSeguridad++;

                                break;
                            case 2:
                                videojuegos++;

                                break;

                            case 3:
                                ia++;
                                break;
                            default:
                                System.out.println(
                                        "Parece que no te interesa ninguna de nuestras ofertas, hasta la proxima!!");
                                break;
                        }
                        if (respuesta2 <= 3 && respuesta2 >= 1) {

                            System.out.println("Que horario te interesa?  1. Mañana | 2. Tarde | 3. Indiferente");

                            respuesta3 = sc.nextInt();

                            switch (respuesta3) {
                                case 1:
                                    mañana++;
                                    break;
                                case 2:
                                    tarde++;
                                    break;
                                case 3:
                                    indiferente++;
                                    break;
                                default:
                                    break;
                            }
                        }

                    }

                } else {
                    System.out.println("FIN PROGRAMA");
                }
            } catch (Exception e) {
                System.out.println("ERROR");
                sc.nextLine();
            }
        } while (respuesta1 != -1);
        double mediaInteresados = (double) interesado / encuestas * 100;
        double mediaCiber = (double) ciberSeguridad / interesado * 100;
        double mediaVideojuegos = (double) videojuegos / interesado * 100;
        double mediaIa = (double) ia / interesado * 100;
        System.out.println("El numero de encuestas fue de: " + encuestas);
        System.out.println("El numero de interesados es de:  " + interesado);
        System.out.printf("La media de interesados es de: %.2f %% \n", mediaInteresados);
        System.out.printf("Ciberseguridad: %.2f  %% \n", mediaCiber);
        System.out.printf("Videojuegos: %.2f %%  \n", mediaVideojuegos);
        System.out.printf("IA: %.2f  %% \n", mediaIa);
    }

}

// Preguntas

// Contador para alumnos contestaron
// Mostrar total de respuestas y porcentaje de cada respuesta sobre el total
// entre si quieren o no
// Mostrar total de respuestas y porcentaje de respuestas depsues de decir que
// si le interesa