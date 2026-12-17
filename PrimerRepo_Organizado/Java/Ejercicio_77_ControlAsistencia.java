import java.util.Scanner;

public class Ejercicio_77_ControlAsistencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, total, contPerfecta, contFaltas, mayorAsistencia, menorAsistencia, estudianteMayor, estudianteMenor;
        double promedio, porcentaje;
        int[] asistencias = new int[10];

        // Inicialización de los contadores
        total = 0;
        contPerfecta = 0;
        contFaltas = 0;
        estudianteMayor = 0;
        estudianteMenor = 0;

        // Llenado del arreglo
        for (i = 0; i < 10; i++) {
            do {
                System.out.println("Ingrese el total de asistencias del estudiante " + (i + 1));
                asistencias[i] = sc.nextInt();
            } while (asistencias[i] < 0 || asistencias[i] > 5);
        }
        // Cálculo del total de asistencias
        for (i = 0; i < 10; i++) {
            total = total + asistencias[i];
        }
        // Promedio y porcentaje de asistencia del grupo
        promedio = total / 10.0;
        porcentaje = promedio * 100 / 5;

        // Contar asistencias perfectas y más de dos faltas
        for (i = 0; i < 10; i++) {
            if (asistencias[i] == 5) {
                contPerfecta++;
            }
            if (5 - asistencias[i] > 2) {
                contFaltas++;
            }
        }
        // Estudiante con mayor y menor asistencia
        mayorAsistencia = asistencias[0];
        menorAsistencia = asistencias[0];
        for (i = 0; i < 10; i++) {
            if (asistencias[i] > mayorAsistencia) {
                mayorAsistencia = asistencias[i];
                estudianteMayor = i;
            }
            if (asistencias[i] < menorAsistencia) {
                menorAsistencia = asistencias[i];
                estudianteMenor = i;
            }
        }
        // Presentación de resultados
        System.out.println("El promedio de asistencias es: " + promedio);
        System.out.println("El porcentaje de asistencia del grupo es: " + porcentaje + " %");
        System.out.println("Estudiantes con asistencia perfecta: " + contPerfecta);
        System.out.println("Estudiantes con más de dos faltas: " + contFaltas);
        System.out.println("La mayor asistencia fue: " + mayorAsistencia);
        System.out.println("El estudiante fue: " + (estudianteMayor + 1));
        System.out.println("La menor asistencia fue: " + menorAsistencia);
        System.out.println("El estudiante fue: " + (estudianteMenor + 1));

        // Mensaje si el porcentaje es menor al 70 por ciento
        if (porcentaje < 70) {
            System.out.println("Se recomienda mejorar la asistencia del grupo");
        }

        sc.close();
    }
}