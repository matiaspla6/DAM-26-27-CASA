package ud2;

import java.util.Scanner;
import java.util.Scanner;

public class EncuestaGemini {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int interesado = 0, noInteresado = 0, encuestas = 0;
        int ciberSeguridad = 0, videojuegos = 0, ia = 0;
        int mañana = 0, tarde = 0, indiferente = 0;

        System.out.println("Te ayudamos a elegir Ciclo Formativo entre los siguientes");
        System.out.println("1. Ciberseguridade en contornos das tecnoloxías da información");
        System.out.println("2. Desenvolvemento de videoxogos e realidade virtual");
        System.out.println("3. Intelixencia artificial e big data\n");

        int respuesta1 = 0, respuesta2 = 0, respuesta3 = 0;
        boolean entradaValida; // Variable para sustituir al break

        do {
            System.out.println("Cando remates o ciclo superior, estarías interesad@ en continuar formándote no IES Chan do Monte facendo un Curso de Especialización?");
            
            // VALIDACIÓN PREGUNTA 1 sin break
            entradaValida = false;
            while (!entradaValida) {
                try {
                    System.out.println("1. SI | 2. NO | -1 Para terminar");
                    respuesta1 = sc.nextInt();
                    if (respuesta1 == 1 || respuesta1 == 2 || respuesta1 == -1) {
                        entradaValida = true; // El dato es bueno, esto finaliza el bucle
                    } else {
                        System.out.println("Error, debes introducir 1, 2 o -1.");
                    }
                } catch (Exception e) {
                    System.out.println("ERROR: Introduce un número válido.");
                    sc.nextLine(); // Limpia buffer
                }
            }

            if (respuesta1 == -1) {
                System.out.println("FIN PROGRAMA");
            } else if (respuesta1 == 2) {
                noInteresado++;
                encuestas++;
                System.out.println("Hasta la próxima !!\n");
            } else if (respuesta1 == 1) {
                interesado++;
                encuestas++;
                System.out.println("Cual de los ciclos te interesa? ");
                System.out.println("1. Ciberseguridad | 2. Videojuegos | 3. IA");
                System.out.println("-------------------------------------------");

                // VALIDACIÓN PREGUNTA 2 sin break
                entradaValida = false;
                while (!entradaValida) {
                    try {
                        respuesta2 = sc.nextInt();
                        if (respuesta2 >= 1 && respuesta2 <= 3) {
                            entradaValida = true;
                        } else {
                            System.out.println("Error, elige 1, 2 o 3.");
                        }
                    } catch (Exception e) {
                        System.out.println("ERROR: Introduce un número válido.");
                        sc.nextLine();
                    }
                }

                // Sustituimos el switch por if/else if
                if (respuesta2 == 1) {
                    ciberSeguridad++;
                } else if (respuesta2 == 2) {
                    videojuegos++;
                } else if (respuesta2 == 3) {
                    ia++;
                }

                System.out.println("Que horario te interesa?  1. Mañana | 2. Tarde | 3. Indiferente");

                // VALIDACIÓN PREGUNTA 3 sin break
                entradaValida = false;
                while (!entradaValida) {
                    try {
                        respuesta3 = sc.nextInt();
                        if (respuesta3 >= 1 && respuesta3 <= 3) {
                            entradaValida = true;
                        } else {
                            System.out.println("Error, elige 1, 2 o 3.");
                        }
                    } catch (Exception e) {
                        System.out.println("ERROR: Introduce un número válido.");
                        sc.nextLine();
                    }
                }

                // Sustituimos el switch por if/else if
                if (respuesta3 == 1) {
                    mañana++;
                } else if (respuesta3 == 2) {
                    tarde++;
                } else if (respuesta3 == 3) {
                    indiferente++;
                }
                
                System.out.println("Encuesta guardada.\n");
            }

        } while (respuesta1 != -1);

        // ESTADÍSTICAS PROTEGIDAS CONTRA DIVISIÓN POR CERO
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("El numero de encuestas fue de: " + encuestas);
        
        if (encuestas > 0) {
            double mediaInteresados = (double) interesado / encuestas * 100;
            System.out.println("El numero de interesados es de:  " + interesado);
            System.out.printf("La media de interesados es de: %.2f %% \n", mediaInteresados);

            if (interesado > 0) {
                System.out.printf("Ciberseguridad: %.2f %% \n", (double) ciberSeguridad / interesado * 100);
                System.out.printf("Videojuegos: %.2f %% \n", (double) videojuegos / interesado * 100);
                System.out.printf("IA: %.2f %% \n", (double) ia / interesado * 100);
                
                System.out.println("\nHorarios:");
                System.out.printf("Mañana: %.2f %% \n", (double) mañana / interesado * 100);
                System.out.printf("Tarde: %.2f %% \n", (double) tarde / interesado * 100);
                System.out.printf("Indiferente: %.2f %% \n", (double) indiferente / interesado * 100);
            }
        }
        sc.close();
    }
}