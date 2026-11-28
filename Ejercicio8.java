package ejercicio8;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[4][4];
            int sumaDiagonal = 0;

            for (int f = 0; f < 4; f++) {
                for (int c = 0; c < 4; c++) {
                    System.out.print("Elemento [" + f + "][" + c + "]: ");
                    matriz[f][c] = teclado.nextInt();
                }
            }

            System.out.print("\nElementos de la diagonal principal: ");
            for (int f = 0; f < 4; f++) {
                for (int c = 0; c < 4; c++) {
                    if (f == c) {
                        System.out.print(matriz[f][c] + " ");
                        sumaDiagonal += matriz[f][c];
                    }
                }
            }

            System.out.println("\nSuma de la diagonal principal: " + sumaDiagonal);
        }
    }
}
