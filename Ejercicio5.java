package ejercicio5;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[] arreglo = new int[12];

            for (int i = 0; i < arreglo.length; i++) {
                System.out.print("Ingrese un número positivo para la posición " + i + ": ");
                int num = teclado.nextInt();

                while (num <= 0) {
                    System.out.print("Error. Debe ser positivo. Intente de nuevo: ");
                    num = teclado.nextInt();
                }

                arreglo[i] = num + i;
            }

            System.out.println("\n--- ARREGLO RESULTANTE ---");
            for (int i = 0; i < arreglo.length; i++) {
                System.out.println("Posición " + i + ": " + arreglo[i]);
            }
        }
    }
}
