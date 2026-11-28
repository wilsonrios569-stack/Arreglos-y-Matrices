package ejercicio4;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[] numeros = new int[20];
            int cantPares = 0, cantImpares = 0;
            int sumaPares = 0, sumaImpares = 0;

            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Ingrese el número " + (i + 1) + ": ");
                numeros[i] = teclado.nextInt();

                if (numeros[i] % 2 == 0) {
                    cantPares++;
                    sumaPares += numeros[i];
                } else {
                    cantImpares++;
                    sumaImpares += numeros[i];
                }
            }

            System.out.println("\n--- RESUMEN PARES E IMPARES ---");
            System.out.println("Cantidad de números pares: " + cantPares);
            System.out.println("Suma de los pares: " + sumaPares);
            System.out.println("Cantidad de números impares: " + cantImpares);
            System.out.println("Suma de los impares: " + sumaImpares);
        }
    }
}
