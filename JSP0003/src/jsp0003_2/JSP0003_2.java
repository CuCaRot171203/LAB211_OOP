/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jsp0003_2;

import jsp0001.JSP0001;

/**
 *
 * @author Admin
 */
public class JSP0003_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Input size of array
        int sizeArray = JSP0001.inputPositiveNumber("Enter size of array: ");
        
        // 2. Generate array with random value
        int[] array = JSP0001.createArray(sizeArray);
        boolean test = true;
        
        // 3. Display unsort array
        JSP0001.Display(array, "Unsorted array: ");
        
        // 4. Sort array by insertion sort
        InsertionSort(array, test);
        
        // 5. Display sorted array
        JSP0001.Display(array, "Sorted array: ");
    }
    
    // Method of Insertion Sort
    private static void InsertionSort1(int[] arr, boolean test){
        int length = arr.length;
        
        // Traverse to last element
        for (int i = 1; i < length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            while(j >= 0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            
            arr[j + 1] = key;
        }
    }

    // Method of Insertion Sort
    private static void InsertionSort2(int[] arr, boolean test){
        int length = arr.length;
        
        // Traverse to last elements
        for (int i = 1; i < length; i++) {
            int key = arr[i];
            int j = i -1;
            
            while(j > 0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            
            arr[j + 1] = key;
        }
    }
    
    // Method of Insertion sort
    private static void InsertionSort3(int[] arr, boolean test){
        int length = arr.length;
        
        for (int i = 1; i < length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            while(j >= 0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j = j -1;
            }
            
            arr[j + 1] = key;
        }
    }

    private static void InsertionSort4(int[] arr, boolean test){
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            while(j >= 0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            
            arr[j + 1] = key;
        }
    }

    private static void InsertionSort5(int[] arr, boolean test){
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            while(j >= 0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            
            arr[j + 1] = key;
        }
    }
    
    private static void InsertionSort(int[] arr, boolean test){
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            while(j >=0 && arr[j] > key){
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            
            arr[j + 1] = key;
        }
    }
}
