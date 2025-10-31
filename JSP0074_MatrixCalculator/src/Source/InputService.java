/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Source;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class InputService {
    
    private static final Scanner sc = new Scanner(System.in);

    // Method check int in range
    public static int checkIntLimit(int min, int max){
        while(true){
            String line = sc.nextLine();
            try {
                int num = Integer.parseInt(line.trim());
                if (num < min || num > max){
                    System.err.println("Input must be between " + min + " and " + max + ". Re-input!");
                    continue;
                }
                return num;
            } catch (NumberFormatException e) {
                System.err.println("Invalid integer. Re-input!");
            }
        }
    }

    // Method check input int
    public static int checkInputInt(){
        while(true){
            String line = sc.nextLine();
            try {
                int result = Integer.parseInt(line.trim());
                return result;
            } catch (NumberFormatException e) {
                System.err.println("Invalid integer. Re-input:");
            }
        }
    }

    // Method get input matrix
    public static int[][] inputMatrix(int num){
        System.out.print("Enter Row Matrix: ");
        int row = checkPositiveInt();
        System.out.print("Enter Column Matrix: ");
        int col = checkPositiveInt();
        int[][] matrix = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print("Enter Matrix " + num + "[" + (i+1) + "][" + (j+1) + "]: ");
                matrix[i][j] = checkInputInt();
            }
        }
        return matrix;
    }

    // helper to ensure row/col positive (>0)
    private static int checkPositiveInt(){
        while (true) {
            int n = checkInputInt();
            if (n <= 0) {
                System.err.print("Value must be positive (>0). Re-input: ");
                continue;
            }
            return n;
        }
    }
}
