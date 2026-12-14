import java.util.Scanner;

public class Ejercicio_69_cargarNotas_y_sacar_promedio {
    public static void main(String[] args) {

        // Crear el objeto para ingresar datos
        Scanner sc = new Scanner(System.in);

        // Definir un arreglo de 5 notas
        double[] notas = new double[5];

        // Declarar e inicializar las variables
        double suma = 0;
        double promedio;

        // Ingresar y acumular las notas
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            suma = suma + notas[i];
        }

        // Mostrar las notas ingresadas
        System.out.println("Las notas ingresadas son:");

        // Recorrer el arreglo para mostrar cada nota
        for (int i = 0; i < notas.length; i++) {
            System.out.println("La nota " + (i + 1) + " es: " + notas[i]);
        }

        // Calcular el promedio de las notas
        promedio = suma / notas.length;

        // Mostrar la suma y el promedio
        System.out.println("La suma de las notas es: " + suma);
        System.out.println("El promedio de las notas es: " + promedio);

        // Cerrar el Scanner
        sc.close();
    }
}