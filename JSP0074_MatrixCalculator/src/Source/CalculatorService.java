/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Source;

/**
 *
 * @author Admin
 */
public class CalculatorService {
    
    // Method display matrix
    public static void displayMatrix(int[][] matrix){
        int row = matrix.length;
        int col = matrix[0].length;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("[" + matrix[i][j] + "]");
            }
            System.out.println();
        }
    }

    // Method of addition matrix
    public static void additionMatrix(){
        int[][] matrix1 = InputService.inputMatrix(1);
        int[][] matrix2 = InputService.inputMatrix(2);

        // check dimensions
        if (matrix1.length != matrix2.length || matrix1[0].length != matrix2[0].length) {
            System.err.println("Two matrices must have the same dimensions for addition.");
            return;
        }

        displayMatrix(matrix1);
        System.out.println("+");
        displayMatrix(matrix2);
        System.out.println("=");

        int row = matrix1.length;
        int col = matrix1[0].length;
        int[][] result = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        displayMatrix(result);
    }

    // Method of subtraction matrix
    public static void subtractionMatrix(){
        int[][] matrix1 = InputService.inputMatrix(1);
        int[][] matrix2 = InputService.inputMatrix(2);

        // check dimensions
        if (matrix1.length != matrix2.length || matrix1[0].length != matrix2[0].length) {
            System.err.println("Two matrices must have the same dimensions for subtraction.");
            return;
        }

        displayMatrix(matrix1);
        System.out.println("-");
        displayMatrix(matrix2);
        System.out.println("=");

        int row = matrix1.length;
        int col = matrix1[0].length;
        int[][] result = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                result[i][j] = matrix1[i][j] - matrix2[i][j];
            }
        }
        displayMatrix(result);
    }

    // Method multiplication matrix
    public static void multiplicationMatrix(){
        int[][] matrix1 = InputService.inputMatrix(1);
        int[][] matrix2 = InputService.inputMatrix(2);

        displayMatrix(matrix1);
        System.out.println("*");
        displayMatrix(matrix2);
        System.out.println("=");

        int row1 = matrix1.length;
        int col1 = matrix1[0].length;
        int row2 = matrix2.length;
        int col2 = matrix2[0].length;
        if(col1 != row2){
            System.err.println("Can't multiply: number of columns of first matrix must equal number of rows of second matrix.");
            return;
        }
        int[][] matrixResult = new int[row1][col2];
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col2; j++) {
                matrixResult[i][j] = 0;
            }
        }
        for (int i = 0; i < row1; i++) {
            for (int j = 0; j < col2; j++) {
                for (int k = 0; k < col1; k++) {
                    matrixResult[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        displayMatrix(matrixResult);
    }
}