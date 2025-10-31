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
public class TaskService {
    CheckInput checkInput = new CheckInput();
    
    // Method check duplicate
    boolean checkDuplicate1(String date, String assignee, double planFrom, double planTo, ArrayList<Task> taskList){
        boolean isExist = false;
        // check tasklist empty
        if(taskList.isEmpty()){
            isExist = false;
        } else {
            // traverse array to check
            for(Task task: taskList){
                if(task.getDate().equals(date) && task.getAssignee().equals(assignee)){
                    if(planFrom >= task.getPlanTo() || planTo <= task.getPlanFrom()){
                        isExist = false;
                    } else {
                        isExist = true;
                    }
                }
            }
        }
        return isExist;
    }
    
    // Method to add task
    public int addTask1(ArrayList<Task> taskList, int id){
        System.out.println("----------------------- Add Task -----------------------");
        
        String RequirementName = checkInput.getString("Requirement Name: ", "", "");
        String TaskType = checkInput.getTaskType("Task Type ID: ");
        String Date = checkInput.getDate("Date: ");
        double PlanFrom = checkInput.getDoubleInRange("From: ", "Plan From must be within 8.0 to 17.0", 8.0, 17.0);
        double PlanTo = checkInput.getDoubleInRange("To: ", "Plan To must be within Plan From to 17.5", PlanFrom + 0.5, 17.5);
        String Assignee = checkInput.getString("Assignee: ", "", "");
        String Reviewer = checkInput.getString("Reviewer: ", "", "");
        boolean isExist = checkDuplicate(Date, Assignee, PlanFrom, PlanTo, taskList);
        
        // in case ID reset if empty list
        int newId = 0;
        if(taskList.isEmpty()){
            newId = 1;
        } else {
            int maxId = 0;
            for(Task task: taskList){
                if(task.getTaskID() > maxId){
                    maxId = task.getTaskID();
                }
                newId = maxId + 1;
            }
        }
        
        // if exist task
        if(isExist){
            System.err.println("Duplicate!!!");
        } else {
            //Task newTask = new Task(id, TaskType, RequirementName, Date, PlanFrom, PlanTo, Assignee, Reviewer);
            Task newTask = new Task(newId, TaskType, RequirementName, Date, PlanFrom, PlanTo, Assignee, Reviewer);
            taskList.add(newTask);
            id++;
            System.err.println("Add successful!!!");
        }
        return id;
    }
    
    // Method to delete task
    public void deleteTask1(ArrayList<Task> taskList){
        // check list empty
        if(taskList.isEmpty()){
            System.err.println("List empty!!!");
        } else {
            System.out.println("----------- Del Task -----------");
            
            Task removeTask = null;
            int taskDeleteID = checkInput.getIntInRange("ID: ", "ID must be a posive integer", 1, Integer.MAX_VALUE);
            
            for (Task task : taskList) {
                if(task.getTaskID() == taskDeleteID){
                    removeTask = task;
                    break;
                }
            }
            
            // check 
            if(removeTask != null){
                taskList.remove(removeTask);
                System.err.println("Delete succesfully!!!");
            } else {
                System.err.println("ID "+taskDeleteID +" is not exist!");
            }
        }
    }
    
    // Method to display task
    public void displayTask1(ArrayList<Task> taskList){
        // check list empty
        if(taskList.isEmpty()){
            System.err.println("List empty!!!");
        } else {
            System.out.println("---------------------------- Tasks ----------------------------");
            System.out.format("%-7s%-20s%-15s%-15s%-15s%-15s%-15s\n",
                    "ID", "Name", "Task Type", "Date", "Time", "Assignee", "Reviewer");
        
            // traverse array to print task
            for(Task task: taskList){
                System.out.format("%-7s%-20s%-15s%-15s%-15s%-15s%-15s\n",
                        task.getTaskID(), task.getRequirementName(),
                        task.getTaskType(), task.getDate(),
                        (task.getPlanTo() - task.getPlanFrom()),
                        task.getAssignee(), task.getReviewer());
            }
        }
    }

    // Method to check duplicate
    boolean checkDuplicate(String date, String assignee, double planFrom, double planTo, ArrayList<Task> taskList){
        boolean isExist = false;
        // check
        if(taskList.isEmpty()){
            isExist = false;
        } else {
            for(Task task: taskList){
                if(task.getDate().equals(date) && task.getAssignee().equals(assignee)){
                    if(planFrom > task.getPlanTo() || planTo < task.getPlanFrom()){
                        isExist = false;
                    } else {
                        isExist = true;
                    }
                }
            }
        }
        return isExist;
    }
    
    // Method to add task
    public int addTask(ArrayList<Task> taskList, int id){
        System.out.println("---------------- Add Task --------------");
        String RequirementName = checkInput.getString("Requirement Name: ", "", "");
        String TaskType = checkInput.getTaskType("Task Type ID: ");
        String Date = checkInput.getDate("Date: ");
        double PlanFrom = checkInput.getDoubleInRange("From: ", "Plan From must be within 8.0 to 17.0", 8.0, 17.0);
        double PlanTo = checkInput.getDoubleInRange("To: ", "Plan To must be within Plan From to 17.5h", PlanFrom + 0.5, 17.5);
        String Assignee = checkInput.getString("Assignee: ", "", "");
        String Reviewer = checkInput.getString("Reviewer: ", "", "");
        boolean isExist = checkDuplicate(Date, Assignee, PlanFrom, PlanTo, taskList);
        
        int newId = 0;
        if(taskList.isEmpty()){
            newId = 1;
        } else {
            int maxId = 0;
            for(Task task: taskList){
                if(task.getTaskID() > maxId){
                    maxId = task.getTaskID();
                }
                newId = maxId + 1;
            }
        }
        
        // check exist task
        if(isExist){
            System.err.println("Duplicate!!!");
        } else {
            Task newTask = new Task(newId, TaskType, RequirementName, Date, PlanFrom, PlanTo, Assignee, Reviewer);
            taskList.add(newTask);
            id++;
            System.err.println("Add successful!!!");
        }
        return id;
    }
    
    // Method to delete task
    public void deleteTask(ArrayList<Task> taskList){
        if(taskList.isEmpty()){
            System.err.println("List is empty!!!");
        } else {
            int taskID = checkInput.getIntInRange("ID: ", "ID must be a positive integer!", 1, Integer.MAX_VALUE);
            Task taskDelete = null;
            
            for(Task task: taskList){
                if(task.getTaskID() == taskID){
                    taskDelete = task;
                    break;
                }
            }
            
            // check founded
            if(taskDelete != null){
                taskList.remove(taskDelete);
                System.err.println("Delete successful!!!");
            } else {
                System.err.println("ID "+taskID+" have not founded!!!");
            }
        }
    }
    
    // Method to display task
    public void displayTask(ArrayList<Task> taskList){
        if(taskList.isEmpty()){
            System.err.println("List is empty!!!");
            return;
        } else {
            System.out.println("---------------------------------- Task ----------------------------");
            System.out.format("%-7s%-20s%-15s%-15s%-15s%-15s%-15s\n",
                    "ID", "Name", "Task Type", "Date", "Time", "Assignee", "Reviewer");
            
            for(Task task: taskList){
                System.out.format("%-7s%-20s%-15s%-15s%-15s%-15s%-15s\n",
                        task.getTaskID(), task.getRequirementName(),
                        task.getTaskType(), task.getDate(),
                        (task.getPlanTo() - task.getPlanFrom()),
                        task.getAssignee(), task.getReviewer());
            }
        }
    }
}
