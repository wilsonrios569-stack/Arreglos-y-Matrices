package ejercicio3;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[] numeros = new int[15];

            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Ingrese el número entero [" + i + "]: ");
                numeros[i] = teclado.nextInt();
            }

            int mayor = numeros[0];
            int menor = numeros[0];
            int posMayor = 0;
            int posMenor = 0;

            for (int i = 1; i < numeros.length; i++) {
                if (numeros[i] > mayor) {
                    mayor = numeros[i];
                    posMayor = i;
                }
                if (numeros[i] < menor) {
                    menor = numeros[i];
                    posMenor = i;
                }
            }

            System.out.println("\n--- ANÁLISIS DEL ARREGLO ---");
            System.out.println("Número mayor: " + mayor + " (Posición: " + posMayor + ")");
            System.out.println("Número menor: " + menor + " (Posición: " + posMenor + ")");
        }
    }
}

