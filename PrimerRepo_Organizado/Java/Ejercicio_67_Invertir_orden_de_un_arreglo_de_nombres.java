import java.util.Scanner;

public class Ejercicio_67_Invertir_orden_de_un_arreglo_de_nombres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String aux;

        // Ingresar la cantidad de estudiantes
        System.out.print("Ingrese la cantidad de estudiantes: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] nombres = new String[n];

        // Ingresar los nombres
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el nombre del estudiante " + (i+1) + ": ");
            nombres[i] = sc.nextLine();
        }

        // Invertir el orden del arreglo
        for (int i = 0; i < n / 2; i++) {
            aux = nombres[i];
            nombres[i] = nombres[n-i-1];
            nombres[n-i-1] = aux;
        }

        // Mostrar el arreglo invertido
        System.out.println("Nombres en orden invertido:");

        for (int i = 0; i < n; i++) {
            System.out.println(nombres[i]);
        }

        sc.close();
    }
}