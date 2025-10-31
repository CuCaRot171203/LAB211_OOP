/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;

import Entity.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import Entity.*;
import FunctionalService.*;
import Helper.*;

/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args) {
        ArrayList<Student> listStudent = new ArrayList<>();
        listStudent.add(new Student("S1", "long", "fall", "Java"));
        listStudent.add(new Student("S2", "long", "summer", ".NET"));
        listStudent.add(new Student("S3", "long", "fall", "C/C++"));
        listStudent.add(new Student("S4", "van", "fall", "Java"));
        listStudent.add(new Student("S5", "van", "spring", "Java"));
        listStudent.add(new Student("S6", "toan", "fall", "C/C++"));
        listStudent.add(new Student("S7", "nam", "fall", "Java"));
        listStudent.add(new Student("S8", "ha", "fall", ".NET"));
        listStudent.add(new Student("S9", "ha", "summer", "Java"));
        listStudent.add(new Student("S10", "man", "fall", "Java"));
        
        int count = listStudent.size();
        while (true) {            
            DisplayService.displayMenu();
            int choice = InputService.getIntInRange("Enter your choice: ", "Input must be in range!", 1, 5);
            switch(choice){
                case 1:
                    StudentService.createStudent(count, listStudent);
                    break;
                case 2:
                    StudentService.findAndSort(listStudent);
                    break;
                case 3:
                    StudentService.updateOrDelete(count, listStudent);
                    break;
                case 4:
                    ReportService.printReport(listStudent);
                    break;
                case 5:
                    System.exit(0);
                    break;
            }
        }
    }
}
