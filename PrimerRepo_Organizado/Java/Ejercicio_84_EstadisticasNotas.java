import java.util.Scanner;

public class Ejercicio_84_EstadisticasNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, aprobados, reprobados;
        double total, promedio, mayorNota, menorNota, rango, porcentaje;
        double[] notas = new double[10];

        // Inicialización de los contadores
        total = 0;
        aprobados = 0;
        reprobados = 0;

        // Llenado del arreglo
        for (i = 0; i < 10; i++) {
            do {
                System.out.println("Ingrese la nota del estudiante " + (i + 1));
                notas[i] = sc.nextDouble();
            } while (notas[i] < 0 || notas[i] > 10);
        }
        // Cálculo del promedio
        for (i = 0; i < 10; i++) {
            total = total + notas[i];
        }
        promedio = total / 10.0;

        // Identificar la nota máxima y mínima
        mayorNota = notas[0];
        menorNota = notas[0];
        for (i = 0; i < 10; i++) {
            if (notas[i] > mayorNota) {
                mayorNota = notas[i];
            }
            if (notas[i] < menorNota) {
                menorNota = notas[i];
            }
        }
        // Cálculo del rango de notas
        rango = mayorNota - menorNota;

        // Contar estudiantes aprobados y reprobados
        for (i = 0; i < 10; i++) {
            if (notas[i] >= 7) {
                aprobados++;
            } else {
                reprobados++;
            }
        }
        // Porcentaje de aprobación
        porcentaje = aprobados * 100.0 / 10;

        // Presentación de resultados
        System.out.println("El promedio es: " + promedio);
        System.out.println("La nota máxima es: " + mayorNota);
        System.out.println("La nota mínima es: " + menorNota);
        System.out.println("El rango de notas es: " + rango);
        System.out.println("Estudiantes aprobados: " + aprobados);
        System.out.println("Estudiantes reprobados: " + reprobados);
        System.out.println("El porcentaje de aprobación es: " + porcentaje + " %");

        // Clasificación del rendimiento
        if (porcentaje > 80) {
            System.out.println("Rendimiento alto");
        } else {
            if (porcentaje >= 50) {
                System.out.println("Rendimiento medio");
            } else {
                System.out.println("Rendimiento bajo");
            }
        }

        sc.close();
    }
}