import java.util.Scanner;

public class Ejercicio_83_CorreccionNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, contInvalidas, contCorrecciones;
        double total, promedio;
        double[] notas = new double[10];

        // Inicialización de los contadores
        total = 0;
        contInvalidas = 0;
        contCorrecciones = 0;

        // Llenado del arreglo sin validación inicial
        for (i = 0; i < 10; i++) {
            System.out.println("Ingrese la nota del estudiante " + (i + 1));
            notas[i] = sc.nextDouble();
        }
        // Contar las notas inválidas
        for (i = 0; i < 10; i++) {
            if (notas[i] < 0 || notas[i] > 10) {
                contInvalidas++;
            }
        }
        // Corrección únicamente de las notas inválidas
        for (i = 0; i < 10; i++) {
            while (notas[i] < 0 || notas[i] > 10) {
                System.out.println("Corrija la nota del estudiante " + (i + 1));
                notas[i] = sc.nextDouble();
                contCorrecciones++;
            }
        }
        // Cálculo del promedio final
        for (i = 0; i < 10; i++) {
            total = total + notas[i];
        }
        promedio = total / 10.0;

        // Presentación del arreglo corregido
        System.out.println("Notas después de la corrección:");
        for (i = 0; i < 10; i++) {
            System.out.println(notas[i]);
        }
        // Presentación de resultados
        System.out.println("Notas inicialmente inválidas: " + contInvalidas);
        System.out.println("Total de ingresos de corrección: " + contCorrecciones);
        System.out.println("El promedio final es: " + promedio);

        sc.close();
    }
}