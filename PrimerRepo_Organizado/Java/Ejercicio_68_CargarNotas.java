import java.util.Scanner;

public class Ejercicio_68_CargarNotas {
    public static void main(String[] args) {

        // Crear el objeto para ingresar datos
        Scanner sc = new Scanner(System.in);

        // Definir un arreglo de 5 notas
        double[] notas = new double[5];

        // Ingresar y almacenar las notas
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Mostrar las notas ingresadas
        System.out.println("Las notas ingresadas son:");

        // Recorrer el arreglo para mostrar cada nota
        for (int i = 0; i < notas.length; i++) {
            System.out.println("La nota " + (i + 1) + " es: " + notas[i]);
        }

        // Cerrar el Scanner
        sc.close();
    }
}