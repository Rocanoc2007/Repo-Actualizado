import java.util.Scanner;
public class Ejercicio_70_Calificaciones_de_un_Paralelo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Declaracion de variables
        int i, contAprobados, contReprobados;
        double suma, promedio, notaAlta, notaBaja;
        int posAlta, posBaja;
        double[] aNotas = new double[12];
        // Inicializacion de contadores
        contReprobados = 0;
        contAprobados = 0;
        suma = 0;
        // Ingreso de notas
        System.out.println("Ingrese las notas del paralelo");
        for (i = 0; i <= 11; i++) {
            do {
                System.out.print("Ingrese la nota del estudiante " + (i + 1) + ": ");
                aNotas[i] = sc.nextDouble();
            } while (aNotas[i] < 0 && aNotas[i] > 10);
            suma = suma + aNotas[i];
        }
        // Mostrar notas
        System.out.println("\nNotas del paralelo:");
        for (i = 0; i <= 11; i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + aNotas[i]);
        }
        // Promedio del paralelo
        promedio = suma / 12;
        // Inicializacion de nota alta y baja
        notaAlta = aNotas[0];
        notaBaja = aNotas[0];
        posAlta = 0;
        posBaja = 0;
        // Procesamiento de notas
        for (i = 0; i <= 11; i++) {
            // Aprobados y reprobados
            if (aNotas[i] >= 7) {
                contAprobados++;
            } else {
                contReprobados++;
            }
            // Nota alta
            if (aNotas[i] > notaAlta) {
                notaAlta = aNotas[i];
                posAlta = i;
            }
            // Nota baja
            if (aNotas[i] < notaBaja) {
                notaBaja = aNotas[i];
                posBaja = i;
            }
        }
        // Mostrar resultados
        System.out.println("\nEl promedio del paralelo es: " + promedio);
        System.out.println("Los estudiantes aprobados son: " + contAprobados);
        System.out.println("Los estudiantes reprobados son: " + contReprobados);
        System.out.println("La nota mas alta es: " + notaAlta);
        System.out.println("Posicion: " + posAlta);
        System.out.println("La nota mas baja es: " + notaBaja);
        System.out.println("Posicion: " + posBaja);
        // Clasificacion del promedio
        if (promedio >= 9) {
            System.out.println("Excelente");
        } else if (promedio >= 7) {
            System.out.println("Bueno");
        } else if (promedio >= 5) {
            System.out.println("Regular");
        } else {
            System.out.println("Deficiente");
        }
        sc.close();
    }
}
