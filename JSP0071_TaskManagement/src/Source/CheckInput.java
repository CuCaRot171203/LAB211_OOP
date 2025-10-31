/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Source;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class CheckInput {
    
    Scanner sc = new Scanner(System.in);
    
    // Method to get in in range
    public int getIntInRange1(String msg, String formatMsg, int min, int max){
        String input;
        int result;
        // loop until user input true
        do {            
            System.out.print(msg);
            input = sc.nextLine().trim();
            // check empty
            if(input.isEmpty()){
                System.err.println("Input couldn't be empty!");
                continue;
            } else {
                // try parse number
                try {
                    result = Integer.parseInt(input);
                    // check in range
                    if(result >= min && result <= max){
                        break;
                    } else {
                        System.err.println("Input must be in range ["+min+", "+max+"]");
                        continue;
                    }
                } catch (Exception e) {
                }
            }
        } while (true);
        return result;
    }
    
    // Method to get String
    public String getString1(String msg, String formatMsg, String regex){
        String input;
        // loop until user input true
        do {            
            System.out.print(msg);
            input = sc.nextLine().trim();
            // check epty
            if(input.isEmpty()){
                System.err.println("Input couldn't be empty!");
                continue;
            } else {
                // check regex empty
                if(regex.isEmpty()){
                    break;
                } else if(input.matches(regex)){
                    break;
                } else {
                    System.err.println(formatMsg);
                    continue;
                }
            }
        } while (true);
        return input;
    }
    
    // Method to get Task Type
    public String getTaskType1(String msg){
        System.out.print(msg);
        String result = "";
        int taskTypeID = getIntInRange(msg, "Input must be integer in range [1, 4]", 1, 4);
        // switch until user input true
        switch(taskTypeID){
            case 1:
                result = "Code";
                break;
            case 2:
                result = "Test";
                break;
            case 3:
                result = "Design";
                break;
            case 4:
                result = "Review";
                break;
        }
        return result;
    }
    
    // Method to get Date
    public String getDate1(String msg){
        SimpleDateFormat formatDate = new SimpleDateFormat("dd-MM-yyyy");
        formatDate.setLenient(false);
        String input = "";
        // loop until user input true
        while(true) {            
            input = getString(msg, "", "");
            // check format
            try {
                Date date = formatDate.parse(input);
                return formatDate.format(date);
            } catch (ParseException e) {
                System.err.println("Input must be right format dd-mm-yyyy");
            }
        } 
    }
    
    // Method to get double in range
    public double getDoubleInRange1(String msg, String formatMsg, double min, double max){
        String input;
        double result;
        String regexDouble = "^(\\d+)(\\.(0|5))?$";
        // loop until user input true
        do {            
            System.out.print(msg);
            input = getString(msg, formatMsg, regexDouble);
            // try parse
            try {
                result = Double.parseDouble(input);
                // check in range
                if(result >= min && result <= max){
                    break;
                } else {
                    System.err.println("Input must be in range ["+min+", "+max+"]");
                    continue;
                }
            } catch (Exception e) {
            }
        } while (true);
        return result;
    }
    
    // Method to get int in range
    public int getIntInRange(String msg, String formatMsg, int min, int max){
        String input;
        int result;
        // loop
        do {            
            System.out.print(msg);
            input = sc.nextLine().trim();
            // check empty
            if(input.isEmpty()){
                System.err.println("Input couldn't be empty!");
                continue;
            } else {
                // try parse
                try {
                    result = Integer.parseInt(input);
                    // check in range
                    if(result >= min && result <= max){
                        break;
                    } else {
                        System.err.println("Input must be a positive integer number in range ["+min+", "+max+"]");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Input must be a positive integer!!!");
                }
            }
        } while (true);
        return result;
    }
    
    // Method to get String
    public String getString(String msg, String formatMsg, String regex){
        String input;
        // loop
        do {   
            System.out.print(msg);
            input = sc.nextLine().trim();
            // check empty
            if(input.isEmpty()){
                System.err.println("Input couldn't be empty!!!");
                continue;
            } else {
                // check regex
                if(regex.isEmpty()){
                    break;
                } else if(input.matches(regex)){
                    break;
                } else {
                    System.out.println(formatMsg);
                    continue;
                }
            }
        } while (true);
        return input;
    }
    
    // Method to get Task Type
    public String getTaskType(String msg){
        String result = "";
        int choice = getIntInRange(msg
                , "Input must be in range [1, 4]" , 1, 4);
        // switch
        switch(choice){
            case 1:
                result = "Code";
                break;
            case 2:
                result = "Test";
                break;
            case 3:
                result = "Design";
                break;
            case 4:
                result = "Review";
                break;
        }
        return result;
    }
    
    // Method to get Date
    public String getDate(String msg){
        SimpleDateFormat formatDate = new SimpleDateFormat("dd-MM-yyyy");
        formatDate.setLenient(false);
        String input = "";
        // loop until user input true
        while (true) {            
            input = getString(msg, "", "");
            
            try {
                Date dateResult = formatDate.parse(input);
                return formatDate.format(dateResult);
            } catch (ParseException e) {
                System.err.println("Input must be follow right format dd-mm-yyyy");
            }
        }
    }
    
    // Method to get double in range
    public double getDoubleInRange(String msg, String formatMsg, double min, double max){
        String input;
        double result;
        String regexDouble = "^(\\d+)(\\.(0|5))?$";
        // loop
        do {            
//            System.out.print(msg);
            input = getString(msg, formatMsg, regexDouble);
            // try parse
            try {
                result = Double.parseDouble(input);
                // check in range
                if(result >= min && result <= max){
                    break;
                } else {
                    System.err.println(formatMsg);
                    continue;
                }
            } catch (Exception e) {
            }
            
        } while (true);
        return result;
    }
    
}
