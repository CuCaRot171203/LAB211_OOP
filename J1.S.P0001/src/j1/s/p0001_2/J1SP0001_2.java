/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package j1.s.p0001_2;

import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

/**
 *
 * @author Thanh Tung
 */
public class J1SP0001_2 {

    // ======= NOTE REQUIREMENTS =========
    /*
    I. Requirements:
        1. Write a system using bubble sort
        2. Input number of array (n>0)
        3. Generate random integer number value of array
        4. Print unsorted and sorted array
    
    II.Step to do with that points:
        1. Input number:
            1.1. Request user input integer number:
                - System input number of array
                - Decimal have boundary of integer
                - Number of array must be integer
                ==> must input integer number 
            1.2. Check condition n>0, if not then force user to re-input
        2. Generate array:
            2.1. Generate array have n elements
            2.2. Generate random integer value of array elements
        3. Screen unsorted array: print number when unsorted
        4. Setting Bubble sort algorithm:
            4.1. Traverse array multiple times
            4.2. On each pass, compare adjacent pairs of elements 
            4.3. If previous element > next element then swap
            4.4. Repeat until there are no more permutations.
        5. Screen sorted element.
    */
    
    // ======== TEST =========
    /*
    1. Test input number in:
    - Number is decimal number (not integer) ==> message, re-input
    - Number is < 0 (out of boudary) ==> message, re-input
    - Input is characters ==> wrong format, re-input
    - Input is space/ null ==> wrong format, re-input
    
    2. Test aray
    
    3. Test sorting
    
    4. Test itergrations
    */
    
    private final static Scanner in = new Scanner(System.in);
    
    private static int checkInputInt(){
        // loop
        while(true){
            String numberIn = in.nextLine().trim();
            // trycatch
            try {
                int numberCheck = Integer.parseInt(numberIn);
                // check valid
                if(numberCheck < 0 || numberCheck == 0){
                    System.err.println("Your input are wrong!");
                    System.out.println("Please input again: ");
                    continue;
                }
                return numberCheck;
            } catch (Exception e) {
                System.err.println("You must input integer number");
                System.out.println("Please input again: ");
            }
        }
    }
    
    // method to input size of array
    private static int inputSizeOfArray(){
        System.out.println("Please input size of array: ");
        int sizeOfArray = checkInputInt();
        return sizeOfArray;
    }
    
    private static int[] getRandomValueOfArray(int sizeArray){
        int[] arrayInput = new int[sizeArray]; // declare an array
        //loop to input value of array menber accept by checkInputInt() function
        for (int i = 0; i < sizeArray; i++) {
            arrayInput[i] = new Random().nextInt(sizeArray); // call to element have index i must be check input
        }
        return arrayInput;
    }
    
    // method of bubble sort algorithm
    private static void bubbleSortAlgorithm(int[] array){
        
        // sort algorithm
        for (int i = 0; i < array.length; i++) {
            // sorted
            for (int j = 0; j < array.length - i - 1; j++) {
                // swap
                if(array[j] > array[j + 1]){
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
    
    
    // bubble sort algorithm reverse
    private static void bubbleSortAlgorithmReverse(int[] array){
        // sort algorithm
        for (int i = 0; i < array.length; i++) {
            // sorted
            for (int j = 0; j < array.length - i - 1; j++) {
                // swap
                if(array[j] < array[j + 1]){
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
    
    // function to print array after sorted by bubble sort algorithm
    private static void printArray(String s, int[] a){
        System.out.println("");
        System.out.print(s);
        // loop to print
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            if(i < a.length - 1){
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        int sizeOfArray = inputSizeOfArray();
        int[] arrayToSort = getRandomValueOfArray(sizeOfArray); 
        printArray("Unsorted array: [", arrayToSort);
        bubbleSortAlgorithmReverse(arrayToSort);
        printArray("Sorted array: [", arrayToSort);
    }   
}
