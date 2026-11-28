package ejercicio1;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[] numeros = new int[10];

            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Ingrese el número para la posición " + i + ": ");
                numeros[i] = teclado.nextInt();
            }

            System.out.println("\n--- VALORES ALMACENADOS ---");
            for (int i = 0; i < numeros.length; i++) {
                System.out.println("Posición " + i + ": " + numeros[i]);
            }
        }
    }
}
