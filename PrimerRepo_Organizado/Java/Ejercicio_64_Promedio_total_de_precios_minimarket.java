import java.util.Scanner;

public class Ejercicio_64_Promedio_total_de_precios_minimarket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double suma = 0, promedio;

        // Ingresar la cantidad de productos
        System.out.print("Ingrese la cantidad de productos: ");
        int n = sc.nextInt();

        double[] precios = new double[n];

        // Ingresar y acumular los precios
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el precio del producto " + (i+1) + ": ");
            precios[i] = sc.nextDouble();
            suma = suma + precios[i];
        }

        // Calcular el promedio
        promedio = suma / n;

        // Mostrar los resultados
        System.out.printf("Precio total: $%.2f%n", suma);
        System.out.printf("Promedio de precios: $%.2f%n", promedio);

        sc.close();
    }
}