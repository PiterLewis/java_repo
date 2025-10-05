package practica2;

public class Ejercicio4 {
    // Crear las matrices como clases
    private int[][] matriz1;
    private int[][] matriz2;
    private int[][] resultado;

    // constructores
    public Ejercicio4() {
        
    	// inicializamos con matrices vacías
        this(new int[][]{{}}, new int[][]{{}});
    }

    
    public Ejercicio4(int[][] matriz1) {
        this(matriz1, new int[][]{{}});
    }

    // Constructor con dos matrices
    public Ejercicio4(int[][] matriz1, int[][] matriz2) {
        this.matriz1 = matriz1;
        this.matriz2 = matriz2;
        this.resultado = multiplicarMatrices(this.matriz1, this.matriz2);
    }

    //  multiplicar matrices
    public int[][] multiplicarMatrices(int[][] m1, int[][] m2) {
        int filasM1 = m1.length;
        int columnasM1 = m1[0].length;
        int filasM2 = m2.length;
        int columnasM2 = m2[0].length;


        // Creamos la matriz de resultados
        int[][] resultado = new int[filasM1][columnasM2];

        // multiplicar las matrices en un for
        for (int i = 0; i < filasM1; i++) {
            for (int j = 0; j < columnasM2; j++) {
                for (int k = 0; k < columnasM1; k++) {
                    resultado[i][j] += m1[i][k] * m2[k][j];
                }
            }
        }

        return resultado;
    }

    
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Resultado de la multiplicación de matrices:\n");
        for (int[] fila : resultado) {
            for (int valor : fila) {
                sb.append(valor).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    
    public static void main(String[] args) {
        
        int[][] matriz1 = {
            {1, 2, 3},
            {4, 5, 6}
        };

        
        int[][] matriz2 = {
            {7, 8},
            {9, 1},
            {2, 3}
        };

        // Creamos el objeto Ejercicio11
        Ejercicio4 ejercicio11 = new Ejercicio4(matriz1, matriz2);
        System.out.println(ejercicio11);
    }
}
