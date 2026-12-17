import java.util.Scanner;

public class Ejercicio_71_Registro_de_gastos_semanales {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        double total, promedio, mayorGasto, menorGasto;
        int i, cont, diaMayor, diaMenor;
        double[] transporte = new double[7];

        // Inicialización de los contadores
        cont = 0;
        total = 0;
        i = 0;
        diaMayor = 0;
        diaMenor = 0;

        // Llenado del arreglo
        System.out.println("Ingrese su gasto diario");
        for (i = 0; i < 7; i++) {
            do {
                transporte[i] = sc.nextDouble();
            } while (transporte[i] < 0);
        }

        // Total gastado en la semana
        for (i = 0; i < 7; i++) {
            total = total + transporte[i];
        }

        // Promedio de la semana
        promedio = total / 7;

        // Día con mayor gasto y menor gasto
        mayorGasto = transporte[0];
        menorGasto = transporte[0];

        for (i = 0; i < 7; i++) {
            if (transporte[i] > mayorGasto) {
                mayorGasto = transporte[i];
                diaMayor = i;
            }

            if (transporte[i] < menorGasto) {
                menorGasto = transporte[i];
                diaMenor = i;
            }

            // Días en los que superó el promedio
            if (transporte[i] > promedio) {
                cont++;
            }
        }

        // Presentación del arreglo
        for (i = 0; i < 7; i++) {
            System.out.println(transporte[i]);
        }

        // Presentación de resultados
        System.out.println("El total es: " + total);
        System.out.println("El promedio semanal es: " + promedio);
        System.out.println("El mayor gasto fue de: " + mayorGasto);
        System.out.println("El día fue: " + (diaMayor + 1));
        System.out.println("El menor gasto fue: " + menorGasto);
        System.out.println("El día fue: " + (diaMenor + 1));
        System.out.println("Superó el promedio un total de: " + cont);

        // Consejo por si gasta más de 20 dólares
        if (total > 20) {
            System.out.println("No gastes en cosas innecesarias");
        }

        sc.close();
    }
}