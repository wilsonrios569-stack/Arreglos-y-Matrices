package ejercicio10;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[3][5];

            for (int f = 0; f < 3; f++) {
                for (int c = 0; c < 5; c++) {
                    System.out.print("Ingrese valor para [" + f + "][" + c + "]: ");
                    int valor = teclado.nextInt();
                    matriz[f][c] = valor + (f * c);
                }
            }

            System.out.println("\n--- MATRIZ RESULTANTE (3x5) ---");
            for (int f = 0; f < 3; f++) {
                for (int c = 0; c < 5; c++) {
                    System.out.print(matriz[f][c] + "\t");
                }
                System.out.println();
            }
        }
    }
}
