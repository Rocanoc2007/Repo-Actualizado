import java.util.Scanner;

public class Ejercicio_63_notas_6_estudiantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[6];

        // Ingresar las notas de los 6 estudiantes
        for (int i = 0; i < notas.length; i++) {
            do {
                System.out.print("Ingrese la nota del estudiante " + (i+1) + ": ");
                notas[i] = sc.nextDouble();

                // Validar la nota ingresada
                if (notas[i] < 0 || notas[i] > 10) {
                    System.out.println("Nota incorrecta");
                }

            } while (notas[i] < 0 || notas[i] > 10);
        }

        // Mostrar los estudiantes aprobados y reprobados
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 7) {
                System.out.println("Estudiante " + (i+1) + ": " + notas[i] + " - Aprobado");
            } else {
                System.out.println("Estudiante " + (i+1) + ": " + notas[i] + " - Reprobado");
            }
        }
        sc.close();
    }
}