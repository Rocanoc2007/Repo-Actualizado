import java.util.Scanner;

public class Ejercicio_85_aNotas_Parte2_PromedioEstudiantes_PromedioMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Matriz de 5 estudiantes y 6 actividades.
        double[][] aNotas = new double[5][6];

        // Declarar e inicializar los acumuladores.
        double suma1 = 0, suma2 = 0, suma3 = 0;
        double suma4 = 0, suma5 = 0, SM = 0;
        double prom1, prom2, prom3, prom4, prom5, PM;

        // Ingresar y acumular las notas.
        System.out.println("Ingrese las notas:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print("Estudiante " + (i + 1) +
                        ", actividad " + (j + 1) + ": ");
                aNotas[i][j] = sc.nextDouble();

                // Cada condicional corresponde a un estudiante.
                if (i == 0) {
                    suma1 = suma1 + aNotas[i][j];
                }
                if (i == 1) {
                    suma2 = suma2 + aNotas[i][j];
                }
                if (i == 2) {
                    suma3 = suma3 + aNotas[i][j];
                }
                if (i == 3) {
                    suma4 = suma4 + aNotas[i][j];
                }
                if (i == 4) {
                    suma5 = suma5 + aNotas[i][j];
                }

                // Acumular todas las notas de la clase.
                SM = SM + aNotas[i][j];
            }
        }

        // Calcular los promedios individuales.
        prom1 = suma1 / 6;
        prom2 = suma2 / 6;
        prom3 = suma3 / 6;
        prom4 = suma4 / 6;
        prom5 = suma5 / 6;

        // Calcular el promedio general de las 30 notas.
        PM = SM / 30;

        // Mostrar los resultados.
        System.out.println("Promedio estudiante 1: " + prom1);
        System.out.println("Promedio estudiante 2: " + prom2);
        System.out.println("Promedio estudiante 3: " + prom3);
        System.out.println("Promedio estudiante 4: " + prom4);
        System.out.println("Promedio estudiante 5: " + prom5);
        System.out.println("Promedio de la clase: " + PM);

        sc.close();
    }
}