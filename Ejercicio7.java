package ejercicio7;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[4][4];
            int sumaTotal = 0;

            for (int f = 0; f < 4; f++) {
                for (int c = 0; c < 4; c++) {
                    System.out.print("Elemento [" + f + "][" + c + "]: ");
                    matriz[f][c] = teclado.nextInt();
                    sumaTotal += matriz[f][c];
                }
            }

            System.out.println("\nLa suma total de todos los elementos es: " + sumaTotal);
        }
    }
}
