import java.util.Scanner;

public class Ejercicio_85_aNotas_Parte1_LlenadoMatriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Matriz de 5 estudiantes y 6 actividades.
        double[][] aNotas = new double[5][6];

        // Ingreso de las notas.
        System.out.println("Ingrese las notas:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print("Estudiante " + (i + 1) +
                        ", actividad " + (j + 1) + ": ");
                aNotas[i][j] = sc.nextDouble();
            }
        }

        // Mostrar la matriz, una fila por estudiante.
        System.out.println("Matriz de notas:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(aNotas[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}