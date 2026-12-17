import java.util.Scanner;

public class Ejercicio_75_AnalisisVentas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, cont, diaMayor, diaMenor;
        double total, promedio, mayorVenta, menorVenta, porcentaje;
        double[] ventas = new double[6];

        // Inicialización de los contadores
        total = 0;
        cont = 0;
        diaMayor = 0;
        diaMenor = 0;

        // Llenado del arreglo
        for (i = 0; i < 6; i++) {
            do {
                System.out.println("Ingrese la venta del día " + (i + 1));
                ventas[i] = sc.nextDouble();
            } while (ventas[i] < 0);
        }
        // Cálculo del total de ventas
        for (i = 0; i < 6; i++) {
            total = total + ventas[i];
        }
        // Promedio de ventas
        promedio = total / 6.0;

        // Día de mayor y menor venta
        mayorVenta = ventas[0];
        menorVenta = ventas[0];
        for (i = 0; i < 6; i++) {
            if (ventas[i] > mayorVenta) {
                mayorVenta = ventas[i];
                diaMayor = i;
            }
            if (ventas[i] < menorVenta) {
                menorVenta = ventas[i];
                diaMenor = i;
            }
        }
        // Contar los días que superaron los 100 dólares
        for (i = 0; i < 6; i++) {
            if (ventas[i] > 100) {
                cont++;
            }
        }
        // Porcentaje de días que superaron la meta
        porcentaje = cont * 100.0 / 6;

        // Presentación de resultados
        System.out.println("El total de ventas es: " + total);
        System.out.println("El promedio diario es: " + promedio);
        System.out.println("La mayor venta fue de: " + mayorVenta);
        System.out.println("El día fue: " + (diaMayor + 1));
        System.out.println("La menor venta fue de: " + menorVenta);
        System.out.println("El día fue: " + (diaMenor + 1));
        System.out.println("Días que superaron los 100 dólares: " + cont);
        System.out.println("El porcentaje de días que superaron la meta es: " + porcentaje + " %");

        sc.close();
    }
}