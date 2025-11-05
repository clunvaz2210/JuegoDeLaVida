import java.sql.*;
import java.util.Random;
import javax.sql.*;

import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int[][] matriz = new int[6][6];
        Random random = new Random();

        // Inicializar la matriz con 0 o 1 aleatorios
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 6; j++) {
                matriz[i][j] = random.nextBoolean() ? 1 : 0;
            }
        }

        int generacion = 1;

        // Bucle principal del juego
        while (true) {
            System.out.println("\n--- MATRIZ ---\n");
            // Imprimir la matriz actual
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 6; j++) {
                    System.out.print(matriz[i][j] + " ");
                }
                System.out.println();
            }


            int[][] nuevaMatriz = new int[6][6];

            // Calcular la siguiente generación (sin azar)
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 6; j++) {

                    int vecinos = 0;

                    // Contar vecinos (mundo esférico)
                    for (int dx = -1; dx <= 1; dx++) {
                        for (int dy = -1; dy <= 1; dy++) {
                            if (dx == 0 && dy == 0) continue;
                            int nx = (i + dx + 6) % 6;
                            int ny = (j + dy + 6) % 6;
                            vecinos += matriz[nx][ny];
                        }
                    }

                    // Reglas clásicas del juego de la vida
                    if (matriz[i][j] == 1) {
                        if (vecinos < 2) {
                            nuevaMatriz[i][j] = 0; // muere por aislamiento
                        } else if (vecinos > 4) {
                            nuevaMatriz[i][j] = 0; // muere por sofocación
                        } else {
                            nuevaMatriz[i][j] = 1; // sobrevive
                        }
                    } else {
                        if (vecinos == 3) {
                            nuevaMatriz[i][j] = 1; // nace nueva célula
                        } else {
                            nuevaMatriz[i][j] = 0; // permanece muerta
                        }
                    }
                }
            }

            matriz = nuevaMatriz;

            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                System.out.println(e.getMessage());
            }

        }
    }
}
