import java.util.Scanner;

public class Ejercicio_80_OrdenarNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, j;
        double aux, mediana, menorNota, mayorNota, diferencia;
        double[] notas = new double[8];

        // Llenado del arreglo
        for (i = 0; i < 8; i++) {
            do {
                System.out.println("Ingrese la nota del estudiante " + (i + 1));
                notas[i] = sc.nextDouble();
            } while (notas[i] < 0 || notas[i] > 10);
        }
        // Ordenar las notas de menor a mayor mediante burbuja
        for (i = 0; i < 7; i++) {
            for (j = 0; j < 7 - i; j++) {
                if (notas[j] > notas[j + 1]) {
                    aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
        // Presentación del arreglo ordenado
        System.out.println("Notas ordenadas de menor a mayor:");
        for (i = 0; i < 8; i++) {
            System.out.println(notas[i]);
        }
        // Cálculo de la mediana
        mediana = (notas[3] + notas[4]) / 2.0;

        // Nota mínima, máxima y diferencia
        menorNota = notas[0];
        mayorNota = notas[7];
        diferencia = mayorNota - menorNota;

        // Presentación de resultados
        System.out.println("La mediana es: " + mediana);
        System.out.println("La nota más baja es: " + menorNota);
        System.out.println("La nota más alta es: " + mayorNota);
        System.out.println("La diferencia entre las notas es: " + diferencia);

        sc.close();
    }
}