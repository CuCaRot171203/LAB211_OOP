/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jsp0002_2;

import jsp0001.JSP0001;

/**
 *
 * @author Admin
 */
public class JSP0002_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // 1. User enter a positive number integer
        int sizeArray = JSP0001.inputPositiveNumber("Enter number of array: ");
        
        // 2. Create array by generate random integer in range
        int[] array = JSP0001.createArray(sizeArray);
        boolean test = false;
        
        // 3. Display array before sort
        JSP0001.Display(array, "Unsorted array: ");
        
        // 4. Sort by selection sort
        SelectionSort(array, test);
        
        // 5. Display array after sort
        JSP0001.Display(array, "Sorted array: ");
    }
    
    // Method of algorithm selection sort
    private static void SelectionSort1(int[] arr, boolean test){
        int length = arr.length;
        
        // Traverse to elements before last index
        for (int i = 0; i < length -1; i++) {
            // Declare var minIndex
            int minIndex = i;
            
            // Find min in unsorted part
            for (int j = i + 1; j < length; j++) {
                
                // Condition to save in order
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            
            // swap
            if(minIndex != i){
                int tmp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = tmp;
            }
        }
    }

    // Method of algorithm selection sort
    private static void SelectionSort2(int[] arr, boolean test){
        int length = arr.length;
        
        // Traverse array to element before last index
        for (int i = 0; i < length - 1; i++) {
            int minIndex = i;
            
            for (int j = i + 1; j < length; j++) {
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            
            // swap 
            if(minIndex != i){
                int temp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = temp;
            }
        }
    }

    // Method of algorithm selection sort
    private static void SelectionSort3(int[] arr, boolean test){
        int length = arr.length;
        
        for (int i = 0; i < length -1; i++) {
            int minIndex = i;
            
            for (int j = i + 1; j < length; j++) {
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            
            // swap
            if(minIndex != i){
                int tmp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = tmp;
            }
        }
    }

    private static void SelectionSort4(int[] arr, boolean test){
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            
            for (int j = i + 1; j < arr.length; j++) {
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            
            
            // swap
            if(minIndex != i){
                int tmp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = tmp;
            }
        }
    }

    private static void SelectionSort(int[] arr, boolean test){
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            
            for (int j = i + 1; j < arr.length; j++) {
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            
            if(minIndex != i){
                int tmp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = tmp;
            }
        }
    }
}
