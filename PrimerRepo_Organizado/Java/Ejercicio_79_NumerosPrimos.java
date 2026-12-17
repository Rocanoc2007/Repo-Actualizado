import java.util.Scanner;

public class Ejercicio_79_NumerosPrimos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, j, cont, suma;
        int[] numeros = new int[10];
        int[] primos = new int[10];

        // Inicialización de los contadores
        cont = 0;
        suma = 0;

        // Llenado del arreglo
        for (i = 0; i < 10; i++) {
            do {
                System.out.println("Ingrese el número " + (i + 1));
                numeros[i] = sc.nextInt();
            } while (numeros[i] <= 0);
        }
        // Determinar cuáles números son primos
        // Se guarda 1 si es primo y 0 si no es primo
        for (i = 0; i < 10; i++) {
            primos[i] = 0;
            if (numeros[i] > 1) {
                primos[i] = 1;
                for (j = 2; j < numeros[i]; j++) {
                    if (numeros[i] % j == 0) {
                        primos[i] = 0;
                        break;
                    }
                }
            }
        }
        // Contar y sumar los números primos
        for (i = 0; i < 10; i++) {
            if (primos[i] == 1) {
                cont++;
                suma = suma + numeros[i];
            }
        }
        // Mostrar los números primos y sus posiciones
        System.out.println("Números primos encontrados:");
        for (i = 0; i < 10; i++) {
            if (primos[i] == 1) {
                System.out.println("Número: " + numeros[i] + " Posición: " + (i + 1));
            }
        }
        if (cont == 0) {
            System.out.println("No se encontraron números primos");
        }
        // Presentación de resultados
        System.out.println("Cantidad de números primos: " + cont);
        System.out.println("La suma de los números primos es: " + suma);

        // Determinar si la mayoría son primos
        if (cont > 5) {
            System.out.println("La mayoría de los números son primos");
        } else {
            System.out.println("No hay mayoría de números primos");
        }

        sc.close();
    }
}