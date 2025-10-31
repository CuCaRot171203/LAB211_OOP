/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package contactmanagement1;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Validation {
 
    private final static Scanner in = new Scanner(System.in);
    private final static String VALID_PHONE =
            "^(?:\\d{10}"
            + "|\\d{3}[-. ]\\d{3}[-. ]\\d{4}"
            + "|\\(\\d{3}\\) ?\\d{3}[-. ]\\d{4})"
            + "(?:\\s(?:ext|x)\\d{1,6})?$";
    
    // Method to check user input number limit
    public static int checkInputIntLimit(int min, int max){
        // loop until user input correct
        while(true){
            try {
                int result = Integer.parseInt(in.nextLine().trim());
                // check result in range or not
                if(result < min || result > max){
                    throw new NumberFormatException();
                }
                return result;
            } catch (NumberFormatException ex) {
                System.err.println("You must enter number in range ["+min+", "+max+"]");
                System.out.print("Enter again: ");
            }
        }
    }
    
    // Method check user input string
    public static String checkInputString(){
        // loop until user input correct
        while(true){
            try {
                String result = in.nextLine().trim();
                if(result.isEmpty()){
                    throw new Exception();
                }
                return result;
            } catch (Exception e) {
                System.err.println("Input is mustn't be empty!");
                System.out.print("Enter again: ");
            }
        }
    }
    
    // Method check user input yes/no
    public static boolean checkInputYN(){
        // loop until user are input correct
        while(true){
            String result = in.nextLine().trim();
            // return true if user input y/Y
            if(result.equalsIgnoreCase("Y")){
                return true;
            }
            // return false if user input n/N
            if(result.equalsIgnoreCase("N")){
                return false;
            }
            System.err.println("You must input y/N or n/N");
            System.out.print("Enter again: ");
        }
    }
    
    // Method check user input integer
    public static int checkInputInt(){
        // loop until user input correct
        while(true){
            try {
                int result = Integer.parseInt(in.nextLine().trim());
                return result;
            } catch (NumberFormatException e) {
                System.err.println("Please input number!");
                System.out.print("Enter again: ");
            }
        }
    }
    
    // Method check user input phone
    public static String checkInputPhone(){
        // loop until user input correct
        while(true){
            String result = checkInputString();
            if(result.matches(VALID_PHONE)){
                return result;
            }
            System.err.println("Please input Phone follow: \n"
                    + "* 1234567890\n"
                    + "* 123-456-7890\n"
                    + "* 123-456-7890 x1234\n"
                    + "* 123-456-7890 ext1234\n"
                    + "* (123)-456-7890\n"
                    + "* 123.456.7890\n"
                    + "* 123 456 7890");
            System.out.print("Enter again: ");
        }
    }
}
