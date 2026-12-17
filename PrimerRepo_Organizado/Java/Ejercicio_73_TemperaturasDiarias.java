import java.util.Scanner;

public class Ejercicio_73_TemperaturasDiarias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, cont, diaMayor, diaMenor;
        double total, promedio, mayorTemp, menorTemp;
        double[] temperaturas = new double[10];

        // Inicialización de los contadores
        total = 0;
        cont = 0;
        diaMayor = 0;
        diaMenor = 0;

        // Llenado del arreglo
        for (i = 0; i < 10; i++) {
            System.out.println("Ingrese la temperatura del día " + (i + 1));
            temperaturas[i] = sc.nextDouble();
        }
        // Suma de las temperaturas
        for (i = 0; i < 10; i++) {
            total = total + temperaturas[i];
        }
        // Promedio de temperaturas
        promedio = total / 10.0;

        // Día con mayor y menor temperatura
        mayorTemp = temperaturas[0];
        menorTemp = temperaturas[0];
        for (i = 0; i < 10; i++) {
            if (temperaturas[i] > mayorTemp) {
                mayorTemp = temperaturas[i];
                diaMayor = i;
            }
            if (temperaturas[i] < menorTemp) {
                menorTemp = temperaturas[i];
                diaMenor = i;
            }
        }
        // Contar los días que superaron los 25 grados
        for (i = 0; i < 10; i++) {
            if (temperaturas[i] > 25) {
                cont++;
            }
        }
        // Presentación de resultados
        System.out.println("La temperatura promedio es: " + promedio);
        System.out.println("La temperatura más alta es: " + mayorTemp);
        System.out.println("El día fue: " + (diaMayor + 1));
        System.out.println("La temperatura más baja es: " + menorTemp);
        System.out.println("El día fue: " + (diaMenor + 1));
        System.out.println("Días con temperatura superior a 25 grados: " + cont);

        // Clasificación del clima
        if (promedio > 25) {
            System.out.println("Clima caluroso");
        } else {
            if (promedio >= 20) {
                System.out.println("Clima templado");
            } else {
                System.out.println("Clima fresco");
            }
        }

        sc.close();
    }
}