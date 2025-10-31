/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Helper;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class InputService {
    
    private static final Scanner sc = new Scanner(System.in);
    
    // Method get int in range
    public static int getIntInRange(String msg, String outRangeMsg, int min, int max){
        String input;
        int result;
        do {            
            System.out.print(msg);
            input = sc.nextLine().trim();
            // check empty
            if(input.isEmpty()){
                System.err.println("Input couldn't be empty!");
                continue;
            } else {
                try {
                    result = Integer.parseInt(input);
                    if(result >= min && result <= max){
                        break;
                    } else {
                        System.err.println(outRangeMsg);
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.err.println(outRangeMsg);
                }
            }
        } while (true);
        return result;
    }
    
    // Method get String
    public static String getString(String msg){
        String input;
        do {            
            System.out.print(msg);
            input = sc.nextLine().trim();
            if(input.isEmpty()){
                System.err.println("Input couldn't be empty!!!");
                continue;
            } else {
                break;
            }
        } while (true);
        return input;
    }
    
    // Method get Input YN
    public static boolean getInputYN(String msg){
        String input;
        // loop until user input true
        while(true){
            input = getString(msg);
            if(input.equalsIgnoreCase("Y")){
                return false;
            }
            if(input.equalsIgnoreCase("N")){
                return true;
            }
            System.err.println("Input must be y/Y or n/N");
            System.out.print("Enter again: ");
        }
    }
    
    // Method get input UD
    public static boolean getInputUD(String msg){
        String input;
        // loop until user input true
        while(true){
            input = getString(msg);
            if(input.equalsIgnoreCase("U")){
                return false;
            }
            if(input.equalsIgnoreCase("D")){
                return true;
            }
            System.err.println("Input must be u/U or d/D");
            System.out.print("Enter again: ");
        }
    }

    // Method get course name
    public static String getCourseName(String msg){
        String input;
        // loop until user input true
        while(true){
            input = getString(msg);
            // check input course is Java/ .Net/ C/C++
            if(input.equalsIgnoreCase("java")
                    || input.equalsIgnoreCase(".net")
                    || input.equalsIgnoreCase("c/c++")){
                return input;
            }
            System.err.println("Input must be java | .net | c/c++");
            System.out.print("Enter again: ");
        }
    }
}