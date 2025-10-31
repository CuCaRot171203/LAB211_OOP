/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package binarysearch_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import mylibbubble.MyLibBubble;
/**
 *
 * @author Admin
 */
public class BinarySearch_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Input range of array
        int sizeArray = MyLibBubble.inputPositiveNumber("Enter number of array: ");
        
        // 2. Create array by random value generation
        int[] array = MyLibBubble.createArray(sizeArray);
        
        // 3. Sort array by bubble sort
        MyLibBubble.BubbleSort(array);
        
        // 4. Display array
        MyLibBubble.DisplayArray(array, "Sorted array: ");
        
        // 5. Input number want to found
        int numberSearch = MyLibBubble.inputPositiveNumber("Enter value want to search: ");
//        boolean test = true;
        boolean test = false;
        
        // 6. Binary search
        List<Integer> foundIndexes = binarySearch(array, numberSearch, 0, array.length - 1, test);
        
        if(foundIndexes.isEmpty()){
            System.out.println("Value " + numberSearch + " not found.");
        } else {
            System.out.print("Found value " +numberSearch+" at indexes: ");
            for (int i = 0; i < foundIndexes.size(); i++) {
                System.out.print(foundIndexes.get(i));
                if(i < foundIndexes.size() - 1){
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    // Method to slice array
    private static int[] sliceArray1(int[] array, int left, int right){
        if(left > right){
            return new int[0];
        }
        
        return Arrays.copyOfRange(array, left, right + 1);
    }
    
    // Method of binary search
    private static List<Integer> binarySearch1(int[] array, int value, int left, int right, boolean test){
        if(left > right){
            if(test){
                System.out.println("Because left = " + left + " > right = " + right + " -> STOP (empty range)" );
            }
            return Collections.emptyList();
        }
        
        int mid = left + (right - left)/2;
        int[] slice = sliceArray(array, left, right);
        
        // Case: found
        if(array[mid] == value){
            if(test){
                System.out.println("\nLeft = " + left + " have value: "+ array[left]
                                + "\nMid = "+ mid + " have value: "+ array[mid]
                                + "\nRight = " + right + " have value: " + array[right]
                                + "\nSlice = " + Arrays.toString(slice)
                                + "\n-> FOUND value at mid, search both sides"
                                + "\n-> Found value at index " + mid);
            }
            List<Integer> res = new ArrayList<>();
            List<Integer> leftPart = binarySearch(array, value, left, mid - 1, test);
            List<Integer> rightPart = binarySearch(array, value, mid + 1, right, test);
            res.addAll(leftPart);
            res.add(mid);
            res.addAll(rightPart);
            
            return res;
        } else if(array[mid] < value){
            if(test){
                System.out.println("\nLeft = " + left + " have value: "+ array[left]
                                + "\nMid = "+ mid + " have value: "+ array[mid]
                                + "\nRight = " + right + " have value: " + array[right]
                                + "\nSlice = " + Arrays.toString(slice)
                                + "\n-> GO RIGHT (Value > Mid)");
            }
            return binarySearch(array, value, mid + 1, right, test);
        } else {
            if(test){
               System.out.println("\nLeft = " + left + " have value: "+ array[left]
                                + "\nMid = "+ mid + " have value: "+ array[mid]
                                + "\nRight = " + right + " have value: " + array[right]
                                + "\nSlice = " + Arrays.toString(slice)
                                + "\n-> GO LEFT (Value < Mid)"); 
            }
            return binarySearch(array, value, left, mid - 1, test);
        }
    }
    
    // Method of slice array
    private static int[] sliceArray(int[] array, int left, int right){
        if(left > right){
            return new int[0];
        }
        return Arrays.copyOfRange(array, left, right + 1);
    }

    // Method of binary search
    private static List<Integer> binarySearch(int[] array, int value, int left, int right, boolean test){
        if(left > right){
            return Collections.emptyList();
        }
        
        int mid = left + (right - left)/2;
        int[] slice = sliceArray(array, left, right);
        
        if(array[mid] == value){
            List<Integer> res = new ArrayList<>();
            List<Integer> leftPart = binarySearch(array, value, left, mid -1, test);
            List<Integer> rightPart = binarySearch(array, value, mid + 1, right, test);
            res.addAll(leftPart);
            res.add(mid);
            res.addAll(rightPart);
            
            return res;
        } else if(array[mid] < value){
            return binarySearch(array, value, mid + 1, right, test);
        } else {
            return binarySearch(array, value, left, mid - 1, test);
        }
    }
}
