import java.util.Scanner;

public class Ejercicio_82_PromedioMovil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, cont, diaMayor;
        double total, promedioGeneral, mayorPromedio;
        double[] temperaturas = new double[9];
        double[] promedios = new double[7];

        // Inicialización de los contadores
        total = 0;
        cont = 0;
        diaMayor = 0;

        // Llenado del arreglo de temperaturas
        for (i = 0; i < 9; i++) {
            System.out.println("Ingrese la temperatura del día " + (i + 1));
            temperaturas[i] = sc.nextDouble();
        }
        // Cálculo de los promedios móviles de tres días
        for (i = 0; i < 7; i++) {
            promedios[i] = (temperaturas[i] + temperaturas[i + 1] + temperaturas[i + 2]) / 3.0;
        }
        // Presentación de los promedios móviles
        for (i = 0; i < 7; i++) {
            System.out.println("Promedio de los días " + (i + 1) + " " + (i + 2) + " " + (i + 3) + " : " + promedios[i]);
        }
        // Identificar el promedio móvil más alto
        mayorPromedio = promedios[0];
        for (i = 0; i < 7; i++) {
            if (promedios[i] > mayorPromedio) {
                mayorPromedio = promedios[i];
                diaMayor = i;
            }
        }
        // Cálculo del promedio general
        for (i = 0; i < 9; i++) {
            total = total + temperaturas[i];
        }
        promedioGeneral = total / 9.0;

        // Contar promedios móviles que superaron el promedio general
        for (i = 0; i < 7; i++) {
            if (promedios[i] > promedioGeneral) {
                cont++;
            }
        }
        // Presentación de resultados
        System.out.println("El promedio móvil más alto es: " + mayorPromedio);
        System.out.println("Corresponde a los días: " + (diaMayor + 1) + " " + (diaMayor + 2) + " " + (diaMayor + 3));
        System.out.println("El promedio general es: " + promedioGeneral);
        System.out.println("Promedios móviles que superaron el promedio general: " + cont);

        sc.close();
    }
}