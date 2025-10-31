/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package jsp0006_5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mylibbubble.MyLibBubble;
/**
 *
 * @author Admin
 */
public class JSP0006_5 {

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
        boolean test = false;
        
        // 6. Binary search
        List<Integer> foundIndexes = binarySearch(array, numberSearch, 0, array.length - 1);
    
        if(foundIndexes.isEmpty()){
            System.out.println("Value " + numberSearch + " not found. ");
        } else {
            StringBuilder result = new StringBuilder();
            for (int i = 0; i < foundIndexes.size(); i++) {
                if(i > 0){
                    result.append(" ");
                }
                result.append(foundIndexes.get(i));
            }
            System.out.println("Found value " + numberSearch + " at index " + result.toString());
        }
    }
    
    // method of binary search
    private static List<Integer> binarySearch(int[] array, int value, int left, int right){
        if(left > right){
            return Collections.emptyList();
        }
        
        int mid = left + (right - left)/ 2;
        
        if(array[mid] == value){
            List<Integer> res = new ArrayList<>();
            List<Integer> leftPart = binarySearch(array, value, left, mid - 1);
            List<Integer> rightPart = binarySearch(array, value, mid + 1, right);
            res.addAll(leftPart);
            res.add(mid);
            res.addAll(rightPart);
            
            return res;
        } else if(array[mid] < value){
            return binarySearch(array, value, mid + 1, right);
        } else {
            return binarySearch(array, value, left, mid - 1);
        }
    }
}
