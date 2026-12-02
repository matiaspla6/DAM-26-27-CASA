package ud3.ejercicios.ArraysExamen;

import java.time.Duration;
import java.time.LocalTime;

public class HorarioSemanal {
    public static void main(String[] args) {

        LocalTime horarioSemanal[][] = { // [5][2]
                {
                        LocalTime.of(10, 0),
                        LocalTime.of(19, 0)
                },
                {
                        LocalTime.of(9, 0),
                        LocalTime.of(17, 0)
                },
                {
                        LocalTime.of(12, 0),
                        LocalTime.of(19, 0)

                },
                {
                        LocalTime.of(9, 0),
                        LocalTime.of(21, 0)

                },
                {
                        LocalTime.of(10, 0),
                        LocalTime.of(16, 0)

                }
        };

        informeHorarioSemanal(horarioSemanal);
    }

    public static void informeHorarioSemanal(LocalTime[][] horario) {
        String[] dias = { "Lunes", "Martes", "Miércoles", "Jueves", "Viernes" };
        String diaMasTrabajado = "";
        Duration horasMax = Duration.between(horario[0][0], horario[0][1]);
        Duration totalTrabajado = Duration.ZERO;

        Duration trabajado;
        LocalTime diaMasTarde = LocalTime.MIN;

        for (int i = 0; i < horario.length; i++) {
            System.out.print("Horas del " + dias[i] + " fueron: ");
            trabajado = Duration.between(horario[i][0], horario[i][1]);
            System.out.print(trabajado.toHours());
            System.out.println();
            if (trabajado.toHoursPart() > horasMax.toHoursPart()) {
                horasMax = trabajado;
                diaMasTrabajado = dias[i];
            }
            totalTrabajado = totalTrabajado.plus(trabajado);
            if (horario[i][1].getHour() > diaMasTarde.getHour()) {
                diaMasTarde = horario[i][1];
            }
        }

        System.out.println(
                "El día " + diaMasTrabajado + " fue el mas trabajado con un total de " + horasMax.toHours() + " horas");

        System.out.println("El total de horas semanales trabajadas fue de: " + totalTrabajado.toHours());

    }

}
