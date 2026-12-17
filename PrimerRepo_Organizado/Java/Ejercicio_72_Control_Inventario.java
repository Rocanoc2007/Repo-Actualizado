import java.util.Scanner;

public class Ejercicio_72_Control_Inventario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, cont, mayorStock, menorStock, productoMayor, productoMenor, total;
        double promedio;
        int[] stock = new int[8];

        // Inicialización de los contadores
        total = 0;
        cont = 0;
        productoMayor = 0;
        productoMenor = 0;

        // Llenado del arreglo
        for (i = 0; i < 8; i++) {
            do {
                System.out.println("Ingrese el stock del producto " + (i + 1));
                stock[i] = sc.nextInt();
            } while (stock[i] < 0);
        }
        // Cálculo del stock total
        for (i = 0; i < 8; i++) {
            total = total + stock[i];
        }
        // Promedio de stock por producto
        promedio = total / 8.0;

        // Producto con mayor y menor stock
        mayorStock = stock[0];
        menorStock = stock[0];
        for (i = 0; i < 8; i++) {
            if (stock[i] > mayorStock) {
                mayorStock = stock[i];
                productoMayor = i;
            }
            if (stock[i] < menorStock) {
                menorStock = stock[i];
                productoMenor = i;
            }
        }
        // Contar los productos con stock bajo
        for (i = 0; i < 8; i++) {
            if (stock[i] < 5) {
                cont++;
            }
        }
        // Listado de productos que necesitan reposición
        System.out.println("Productos que necesitan reposición:");
        for (i = 0; i < 8; i++) {
            if (stock[i] < 5) {
                System.out.println("Producto " + (i + 1) + " Stock: " + stock[i]);
            }
        }
        if (cont == 0) {
            System.out.println("Ningún producto necesita reposición");
        }
        // Presentación de resultados
        System.out.println("El stock total es: " + total);
        System.out.println("El promedio por producto es: " + promedio);
        System.out.println("El mayor stock es: " + mayorStock);
        System.out.println("El producto fue: " + (productoMayor + 1));
        System.out.println("El menor stock es: " + menorStock);
        System.out.println("El producto fue: " + (productoMenor + 1));
        System.out.println("Productos con stock bajo: " + cont);

        sc.close();
    }
}