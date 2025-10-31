/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Service;

import java.util.ArrayList;
import java.util.Scanner;
import Object.*;

/**
 *
 * @author Admin
 */
public class CheckInput {
    Scanner sc = new Scanner(System.in);
    
    // Method to check account
    public boolean checkAccountNumber(String accountNumber){
        AccountList listAccount = new AccountList();
        ArrayList<Account> accountListDB = listAccount.database();
        // check list empty
        if(accountListDB.isEmpty()){
            return false;
        } else {
            for(Account account: accountListDB){
                if(account.getAccount().equals(accountNumber)){
                    return true;
                }
            }
        }
        return false;
    }
    
    // Method to check password
    public boolean checkPassword(String accountNumber, String password){
        AccountList listAccount = new AccountList();
        ArrayList<Account> accountListDB = listAccount.database();
        // check empty
        if(accountListDB.isEmpty()){
            return false;
        } else {
            for(Account account : accountListDB){
                if(account.getAccount().equals(accountNumber) 
                        && account.getPassword().equals(password)){
                    return true;
                }
            }
        }
        return false;
    }
    
    // Method to get choice
    public int getChoice(String msg, int min, int max){
        int choice = 0;
        String input = "";
        // loop until user input true
        do {            
            System.out.print(msg);
            input = sc.nextLine();
            // check empty
            if(input.isEmpty()){
                System.err.println("Choice could not be empty!");
                System.out.print("Enter again:");
                continue;
            } else {
                try {
                    choice = Integer.parseInt(input);
                    // check match in range
                    if(choice >= min && choice <= max){
                        break;
                    } else {
                        System.err.println("Choice must be in range ["+min+", "+max+"]");
                        System.out.print("Enter again: ");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Choice must be a positive integer number!");
                    System.out.print("Enter again: ");
                    continue;
                }
            }
        } while (true);
        return choice;
    }
    
    // Method get String
    public String getString(String msg, String formatMsg, String regex){
        String input;
        // loop until user input true
        do {
            System.out.print(msg);
            input = sc.nextLine().trim();
            // check empty
            if(input.isEmpty()){
                System.err.println("Input couldn' be empty");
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
    
    // Method get account number
    public String getAccountNumber(String msg, String formatMsg){
        String input;
        String regex = "^[0-9]{10}$";
        // loop until user input correct
        do {            
            System.out.print(msg);
            input = getString(msg, formatMsg, regex);
            // check empty
            if(input.isEmpty()){
                System.err.println("Input could not be empty!");
                continue;
            } else {
                break;
            }
        } while (true);
        return input;
    }
    
    // Method get password
    public String getPassword(String msg, String formatMsg){
        String input;
        String regexPassword = "^[a-zA-Z0-9]*(([a-zA-Z]+[0-9]+)"
                + "|[0-9]+[a-zA-Z]+)[a-zA-Z0-9]*$";
        
        input = getString(msg, formatMsg, regexPassword);
        return input;
    }
    
    // Method to get captcha
    public String getCaptcha(String msg, String errorMsg){
        String input = getString(msg, errorMsg, "");
        return input;
    }
}
