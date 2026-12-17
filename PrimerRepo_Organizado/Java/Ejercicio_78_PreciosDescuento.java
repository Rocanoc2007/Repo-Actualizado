import java.util.Scanner;

public class Ejercicio_78_PreciosDescuento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, cont;
        double totalOriginal, totalFinal, ahorro;
        double[] precios = new double[7];
        double[] preciosFinales = new double[7];

        // Inicialización de los contadores
        totalOriginal = 0;
        totalFinal = 0;
        cont = 0;

        // Llenado del arreglo de precios originales
        for (i = 0; i < 7; i++) {
            do {
                System.out.println("Ingrese el precio del producto " + (i + 1));
                precios[i] = sc.nextDouble();
            } while (precios[i] < 0);
        }
        // Llenado del arreglo de precios finales
        for (i = 0; i < 7; i++) {
            if (precios[i] > 15) {
                preciosFinales[i] = precios[i] - precios[i] * 0.1;
            } else {
                preciosFinales[i] = precios[i];
            }
        }
        // Cálculo del total original
        for (i = 0; i < 7; i++) {
            totalOriginal = totalOriginal + precios[i];
        }
        // Cálculo del total con descuentos
        for (i = 0; i < 7; i++) {
            totalFinal = totalFinal + preciosFinales[i];
        }
        // Contar los productos que recibieron descuento
        for (i = 0; i < 7; i++) {
            if (precios[i] > 15) {
                cont++;
            }
        }
        // Cálculo del ahorro total
        ahorro = totalOriginal - totalFinal;

        // Presentación de los precios originales y finales
        for (i = 0; i < 7; i++) {
            System.out.println("Producto " + (i + 1) + " Precio original: " + precios[i] + " Precio final: " + preciosFinales[i]);
        }
        // Presentación de resultados
        System.out.println("El total original es: " + totalOriginal);
        System.out.println("El total con descuentos es: " + totalFinal);
        System.out.println("Productos que recibieron descuento: " + cont);
        System.out.println("El ahorro total es: " + ahorro);

        sc.close();
    }
}