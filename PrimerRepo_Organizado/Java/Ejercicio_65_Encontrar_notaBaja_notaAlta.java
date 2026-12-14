import java.util.Scanner;

public class Ejercicio_65_Encontrar_notaBaja_notaAlta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] nota = new double[5];
        double notaAlta, notaBaja;

        // Ingresar las notas de los estudiantes
        for (int i = 0; i < nota.length; i++) {
            System.out.print("Ingrese la nota " + (i+1) + ": ");
            nota[i] = sc.nextDouble();
        }

        // Inicializar la nota alta y baja
        notaAlta = nota[0];
        notaBaja = nota[0];

        // Comparar las notas del arreglo
        for (int i = 1; i < nota.length; i++) {
            if (nota[i] > notaAlta) {
                notaAlta = nota[i];
            }

            if (nota[i] < notaBaja) {
                notaBaja = nota[i];
            }
        }

        // Mostrar los resultados
        System.out.println("Nota más alta: " + notaAlta);
        System.out.println("Nota más baja: " + notaBaja);

        sc.close();
    }
}