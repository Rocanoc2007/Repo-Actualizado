import java.util.Scanner;

public class Ejercicio_81_BusquedaValor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, buscar, cont;
        double porcentaje;
        int[] numeros = new int[12];

        // Inicialización del contador
        cont = 0;

        // Llenado del arreglo
        for (i = 0; i < 12; i++) {
            System.out.println("Ingrese el número " + (i + 1));
            numeros[i] = sc.nextInt();
        }
        // Solicitud del número a buscar
        System.out.println("Ingrese el número que desea buscar");
        buscar = sc.nextInt();

        // Contar las repeticiones del número buscado
        for (i = 0; i < 12; i++) {
            if (numeros[i] == buscar) {
                cont++;
            }
        }
        // Mostrar las posiciones donde aparece el número
        if (cont > 0) {
            System.out.println("El número se encuentra en las posiciones:");
            for (i = 0; i < 12; i++) {
                if (numeros[i] == buscar) {
                    System.out.println((i + 1));
                }
            }
        } else {
            System.out.println("El número no existe en el arreglo");
        }
        // Cálculo del porcentaje de aparición
        porcentaje = cont * 100.0 / 12;

        // Presentación de resultados
        System.out.println("El número aparece un total de: " + cont + " veces");
        System.out.println("El porcentaje de aparición es: " + porcentaje + " %");

        sc.close();
    }
}