package ejercicio2;

/**
 * @author [Wilson Joel Rios Rios]
 */
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            double[] numeros = new double[10];
            double suma = 0;

            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Ingrese el número real " + (i + 1) + ": ");
                numeros[i] = teclado.nextDouble();
                suma += numeros[i];
            }

            double promedio = suma / numeros.length;

            System.out.println("\n--- RESULTADOS ---");
            System.out.println("Suma total: " + suma);
            System.out.println("Promedio: " + promedio);
        }
    }
}
