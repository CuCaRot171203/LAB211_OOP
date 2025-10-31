/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;
import Service.*;
/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args) {
        Display display = new Display();
        CheckInput checkInput = new CheckInput();
        LoginService loginService = new LoginService();
        
        do {            
            // 1. Display menu
            display.displayMenu();
            
            // 2. Enter choice from user
            int choice = checkInput.getChoice("Please choose one option: ", 1, 3);
            
            // Switch
            switch(choice){
                case 1:
                    loginService.VietnameseSystem();
                    break;
                case 2:
                    loginService.EnglishSystem();
                    break;
                case 3:
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}
