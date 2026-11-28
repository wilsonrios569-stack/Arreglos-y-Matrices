package ejercicio6;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[3][4];

            for (int f = 0; f < 3; f++) {
                for (int c = 0; c < 4; c++) {
                    System.out.print("Ingrese valor [" + f + "][" + c + "]: ");
                    matriz[f][c] = teclado.nextInt();
                }
            }

            System.out.println("\n--- MATRIZ INGRESADA (3x4) ---");
            for (int f = 0; f < 3; f++) {
                for (int c = 0; c < 4; c++) {
                    System.out.print(matriz[f][c] + "\t");
                }
                System.out.println();
            }
        }
    }
}
