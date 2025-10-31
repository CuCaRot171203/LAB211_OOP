/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Source;

/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args) {
        DisplayService.displayMenu();
        int choice = InputService.checkIntLimit(1, 5);
        switch(choice){
            case 1:
                CalculatorService.additionMatrix();
                break;
            case 2:
                CalculatorService.subtractionMatrix();
                break;
            case 3:
                CalculatorService.multiplicationMatrix();
                break;
            case 4:
                System.exit(0);
                break;
        }
    }
}
