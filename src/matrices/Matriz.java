package matrices;

import java.util.Random;

public class Matriz {
    int columnas; 
    int filas;

    public int[][] crearMatriz(int filas, int columnas, int ValorMinimo, int ValorMaximo) { //Defino la matriz.
        this.columnas = columnas;
        this.filas = filas;
        
        int[][] matriz = new int[filas][columnas]; //Creo la matriz
        
        for (int i = 0; i < filas; i++) { //Recorro las filas de la matriz.
            for (int j = 0; j < columnas; j++) { //Recorro las columnas de la matriz.
                matriz[i][j] = generarAleatorio(ValorMinimo, ValorMaximo); //Relleno con números aleatorios.
                System.out.print(matriz[i][j] + " "); //Imprimo la fila.
            }
            System.out.println(""); //Imprimo salto de línea para la maquetación.
        }
        return matriz;
    }
    
    private int generarAleatorio(int min, int max) { //Método para generar valores aleatorios en la matriz.
        Random r = new Random(); 
        return r.nextInt((max - min) + 1) + min;
    }
    
    /**
     * Método para sumar matrices.
     * @param a Primera matriz.
     * @param b Segunda matriz.
     * @return c La matriz resultante.
     * @throws Exception si la matriz no es apta para la suma.
     */
    public int[][] sumar(int[][] a, int[][] b) throws Exception {
        
        comprobarSuma(a, b);

        int filas = a.length;
        int columnas = a[0].length;
        
        int[][] c = new int[filas][columnas];
        
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        return c;
    }
    
    public void comprobarSuma(int[][] a, int[][] b) throws Exception { //Compruebo si, según la lógica matemática es posible la suma.
        if (a.length != b.length || a[0].length != b[0].length) {
            throw new Exception("Las dimensiones de " + a + " y " + b + " no son compatibles para la suma.");
        }
    }
    
    public void comprobarMultiplicacion(int[][] a, int[][] b) throws Exception { //Compruebo si, según la lógica matemática es posible la multiplicación.
        if (a[0].length != b.length) {
            throw new Exception("El número de columnas de " + a + " no coincide con el número de filas de " + b); 
        }
    }
}