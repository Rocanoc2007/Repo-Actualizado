import java.util.Scanner;

public class Ejercicio_74_NotasRecuperacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, contRecuperacion, contAprobados;
        double sumaInicial, sumaFinal, promedioInicial, promedioFinal, notaRecuperacion;
        double[] notas = new double[15];

        // Inicialización de los contadores
        sumaInicial = 0;
        sumaFinal = 0;
        contRecuperacion = 0;
        contAprobados = 0;

        // Llenado del arreglo
        for (i = 0; i < 15; i++) {
            do {
                System.out.println("Ingrese la nota del estudiante " + (i + 1));
                notas[i] = sc.nextDouble();
            } while (notas[i] < 0 || notas[i] > 10);
        }
        // Cálculo del promedio inicial
        for (i = 0; i < 15; i++) {
            sumaInicial = sumaInicial + notas[i];
        }
        promedioInicial = sumaInicial / 15.0;

        // Identificar y contar estudiantes que deben recuperación
        System.out.println("Estudiantes que deben recuperación:");
        for (i = 0; i < 15; i++) {
            if (notas[i] < 7) {
                contRecuperacion++;
                System.out.println("Estudiante " + (i + 1) + " Nota: " + notas[i]);
            }
        }
        if (contRecuperacion == 0) {
            System.out.println("Ningún estudiante debe recuperación");
        }
        // Ingreso de las notas de recuperación
        for (i = 0; i < 15; i++) {
            if (notas[i] < 7) {
                do {
                    System.out.println("Ingrese la nota de recuperación del estudiante " + (i + 1));
                    notaRecuperacion = sc.nextDouble();
                } while (notaRecuperacion < 0 || notaRecuperacion > 10);
                // Reemplazar la nota solo si es mayor
                if (notaRecuperacion > notas[i]) {
                    notas[i] = notaRecuperacion;
                }
            }
        }
        // Cálculo del promedio final
        for (i = 0; i < 15; i++) {
            sumaFinal = sumaFinal + notas[i];
        }
        promedioFinal = sumaFinal / 15.0;

        // Contar estudiantes aprobados después de la recuperación
        for (i = 0; i < 15; i++) {
            if (notas[i] >= 7) {
                contAprobados++;
            }
        }
        // Presentación de resultados
        System.out.println("El promedio inicial es: " + promedioInicial);
        System.out.println("Estudiantes que deben recuperación: " + contRecuperacion);
        System.out.println("El promedio final es: " + promedioFinal);
        System.out.println("Estudiantes aprobados después de la recuperación: " + contAprobados);

        sc.close();
    }
}