import java.util.Scanner;

public class Ejercicio_66_Contar_notas_por_encima_del_promedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, cont = 0;
        double suma = 0, promedio;

        // Ingresar la cantidad de notas
        System.out.print("Ingrese la cantidad de notas: ");
        n = sc.nextInt();

        double[] notas = new double[n];

        // Ingresar y sumar las notas
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
            suma = suma + notas[i];
        }

        // Calcular el promedio del grupo
        promedio = suma / n;

        // Contar las notas superiores al promedio
        for (int i = 0; i < n; i++) {
            if (notas[i] > promedio) {
                cont++;
            }
        }

        // Mostrar los resultados
        System.out.println("Promedio del grupo: " + promedio);
        System.out.println("Notas por encima del promedio: " + cont);

        sc.close();
    }
}