import java.util.Scanner;

public class Ejercicio_85_aNotas_Parte3_PromedioActividades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Matriz de 5 estudiantes y 6 actividades.
        double[][] aNotas = new double[5][6];

        double suma, promedio;

        // Ingreso de las notas.
        System.out.println("Ingrese las notas:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print("Estudiante " + (i + 1) +
                        ", actividad " + (j + 1) + ": ");
                aNotas[i][j] = sc.nextDouble();
            }
        }

        // Recorrer primero las columnas (actividades).
        for (int j = 0; j < 6; j++) {
            suma = 0;

            // Sumar las notas de los cinco estudiantes.
            for (int i = 0; i < 5; i++) {
                suma = suma + aNotas[i][j];
            }

            // Calcular y mostrar el promedio de la actividad.
            promedio = suma / 5;
            System.out.println("Promedio actividad " + (j + 1) +
                    ": " + promedio);
        }

        sc.close();
    }
}