package ejercicio9;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[5][5];

            for (int f = 0; f < 5; f++) {
                for (int c = 0; c < 5; c++) {
                    System.out.print("Elemento [" + f + "][" + c + "]: ");
                    matriz[f][c] = teclado.nextInt();
                }
            }

            int mayor = matriz[0][0];
            int menor = matriz[0][0];

            for (int f = 0; f < 5; f++) {
                for (int c = 0; c < 5; c++) {
                    if (matriz[f][c] > mayor) {
                        mayor = matriz[f][c];
                    }
                    if (matriz[f][c] < menor) {
                        menor = matriz[f][c];
                    }
                }
            }

            System.out.println("\n--- RESULTADOS DE LA MATRIZ 5x5 ---");
            System.out.println("Mayor valor: " + mayor);
            System.out.println("Menor valor: " + menor);
        }
    }
}
