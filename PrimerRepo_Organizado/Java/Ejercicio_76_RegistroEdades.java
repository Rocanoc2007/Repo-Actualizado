import java.util.Scanner;

public class Ejercicio_76_RegistroEdades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Definición de variables
        int i, total, contMenores, contMedios, contMayores, moda, mayorFrecuencia;
        double promedio;
        int[] edades = new int[20];
        int[] frecuencias = new int[26];

        // Inicialización de los contadores
        total = 0;
        contMenores = 0;
        contMedios = 0;
        contMayores = 0;

        // Llenado del arreglo de frecuencias con ceros
        for (i = 0; i < 26; i++) {
            frecuencias[i] = 0;
        }
        // Llenado del arreglo de edades
        for (i = 0; i < 20; i++) {
            do {
                System.out.println("Ingrese la edad del estudiante " + (i + 1));
                edades[i] = sc.nextInt();
            } while (edades[i] < 15 || edades[i] > 40);
        }
        // Cálculo de la edad promedio
        for (i = 0; i < 20; i++) {
            total = total + edades[i];
        }
        promedio = total / 20.0;

        // Contar estudiantes por rangos de edad
        for (i = 0; i < 20; i++) {
            if (edades[i] < 18) {
                contMenores++;
            } else {
                if (edades[i] <= 25) {
                    contMedios++;
                } else {
                    contMayores++;
                }
            }
        }
        // Contar las repeticiones de cada edad
        // La edad 15 ocupa la posición 0 y la edad 40 la posición 25
        for (i = 0; i < 20; i++) {
            frecuencias[edades[i] - 15]++;
        }
        // Buscar la edad que más se repite
        mayorFrecuencia = frecuencias[0];
        moda = 15;
        for (i = 0; i < 26; i++) {
            if (frecuencias[i] > mayorFrecuencia) {
                mayorFrecuencia = frecuencias[i];
                moda = i + 15;
            }
        }
        // Presentación de resultados
        System.out.println("La edad promedio es: " + promedio);
        System.out.println("Menores de 18 años: " + contMenores);
        System.out.println("Entre 18 y 25 años: " + contMedios);
        System.out.println("Mayores de 25 años: " + contMayores);
        System.out.println("La edad que más se repite es: " + moda);
        System.out.println("Número de repeticiones: " + mayorFrecuencia);

        sc.close();
    }
}