package matrices;

import java.util.Scanner;

public class Aplicacion {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Matriz gestorMatrices = new Matriz();
        
        int[][] matrizA = null;
        int[][] matrizB = null;
        int[][] resultado = null;
        int opcion = 0;

        do {
            System.out.println("--PANEL DE GESTIÓN DE MATRICES--");
            System.out.println("1. Definir y Generar Matriz A");
            System.out.println("2. Definir y Generar Matriz B");
            System.out.println("3. Ejecutar Suma (A + B)");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            
            opcion = s.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("--Configuración Matriz A--");
                    matrizA = crearMatriz(s, gestorMatrices);
                    break;

                case 2:
                    System.out.println("--Configuración Matriz B--");
                    matrizB = crearMatriz(s, gestorMatrices);
                    break;

                case 3:
                    System.out.println("--Ejecutando Suma--");
                        try {
                            resultado = gestorMatrices.sumar(matrizA, matrizB);
                            System.out.println("Resultado de la suma:");
                            imprimirMatriz(resultado);
                        } catch (Exception e) {
                            System.err.println("FALLO EN LA OPERACIÓN: " + e.getMessage());
                        }
                    break;

                case 4:
                    System.out.println("Cerrando sistema...");
                    break;

                default:
                    System.out.println("Opción no válida. Inténtelo de nuevo.");
            }

        } while (opcion <=1 && opcion <=4);
    }

    private static int[][] crearMatriz(Scanner s, Matriz gestor) {
        System.out.print("Introduce número de FILAS: ");
        int filas = s.nextInt();
        System.out.print("Introduce número de COLUMNAS: ");
        int columnas = s.nextInt();
        System.out.print("Valor Mínimo aleatorio: ");
        int min = s.nextInt();
        System.out.print("Valor Máximo aleatorio: ");
        int max = s.nextInt();

        System.out.println("Generando matriz...");
        return gestor.crearMatriz(filas, columnas, min, max);
    }

    private static void imprimirMatriz(int[][] matriz) {
        if (matriz == null) return;
        
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}