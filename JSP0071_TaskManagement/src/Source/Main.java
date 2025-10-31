/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Source;

import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Main {
//    public static void main1(String[] args) {
//        CheckInput checkInput = new CheckInput();
//        DisplayService displayService = new DisplayService();
//        TaskService taskService = new TaskService();
//        ArrayList<Task> taskList = new ArrayList<>();
//        int id = 1;
//        int choice;
//        
//        do {            
//            // display menu 
//            displayService.displayMenu();
//            // get choice
//            choice = checkInput.getIntInRange("Enter your choice: ", "Choice must be in range [1, 4]", 1, 4);
//            // choose
//            switch(choice){
//                case 1:
//                    id = taskService.addTask(taskList, id);
//                    break;
//                case 2:
//                    taskService.deleteTask(taskList);
//                    break;
//                case 3:
//                    taskService.displayTask(taskList);
//                    break;
//                case 4:
//                    System.exit(0);
//                    break;
//            }
//        } while (true);
//    }
    
    public static void main(String[] args) {
        CheckInput checkInput = new CheckInput();
        DisplayService displayService = new DisplayService();
        TaskService taskService = new TaskService();
        ArrayList<Task> taskList = new ArrayList<>();
        int id = 1;
        int choice;
        
        do {            
            // display menu
            displayService.displayMenu();
            // check choice
            choice = checkInput.getIntInRange("Enter your choice: ", "Input must be in range [1, 4]", 1, 4);
            // switch case
            switch(choice){
                case 1:
                    id = taskService.addTask(taskList, id);
                    break;
                case 2:
                    taskService.deleteTask(taskList);
                    break;
                case 3:
                    taskService.displayTask(taskList);
                    break;
                case 4:
                    System.exit(0);
                    break;
            }
        } while (true);
    }
}
