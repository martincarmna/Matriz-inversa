import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class MatrizInversa2x2 {

    public static void main(String[] args) {

        String rutaEntrada = "C:\\archivos\\matriz.txt";
        String rutaSalida = "C:\\archivos\\inversa.txt";

        double[][] A = new double[2][2];

        try {
            // Leer la matriz desde el archivo
            Scanner lector = new Scanner(new File(rutaEntrada));
            System.out.println("Leyendo matriz desde " + rutaEntrada);

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    if (lector.hasNextDouble()) {
                        A[i][j] = lector.nextDouble();
                    }
                }
            }
            lector.close();

            // Calcular determinante
            double det = (A[0][0] * A[1][1]) - (A[0][1] * A[1][0]);

            if (det == 0) {
                System.out.println("La matriz NO tiene inversa (determinante = 0).");
                return;
            }

            // Calcular matriz inversa
            double[][] inv = new double[2][2];

            inv[0][0] =  A[1][1] / det;
            inv[0][1] = -A[0][1] / det;
            inv[1][0] = -A[1][0] / det;
            inv[1][1] =  A[0][0] / det;

            // Imprimir matriz inversa en consola
            System.out.println("Matriz inversa:");
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print(inv[i][j] + "  ");
                }
                System.out.println();
            }

            // Guardar la matriz inversa en archivo
            PrintWriter escritor = new PrintWriter(rutaSalida);

            escritor.println(inv[0][0] + "  " + inv[0][1]);
            escritor.println(inv[1][0] + "  " + inv[1][1]);

            escritor.close();

            System.out.println("Inversa guardada en " + rutaSalida);

        } catch (Exception e) {
            System.out.println("Error: no se pudo leer o escribir el archivo.");
        }
    }
}
