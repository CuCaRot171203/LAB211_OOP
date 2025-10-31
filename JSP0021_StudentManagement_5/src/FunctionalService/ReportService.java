/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package FunctionalService;

import Entity.Student;
import Helper.InputService;
import com.sun.corba.se.spi.orbutil.fsm.Input;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author Admin
 */
public class ReportService {
    // Print report
    public static void printReportSample(ArrayList<Student> ls){
        // check empty
        if(ls.isEmpty()){
            System.err.println("List empty!!!");
            return;
        }
        Map<String, Set<String>> courseByStudent = new HashMap<String, Set<String>>();
        Map<String, String> firstCourseByStudent = new HashMap<String, String>();
        for(Student s : ls){
            String stuName = s.getStudentName();
            String courseName = s.getCourseName();
            // save
            if(!firstCourseByStudent.containsKey(stuName)){
                firstCourseByStudent.put(stuName, courseName);
            }
            Set<String> set = courseByStudent.get(stuName);
            if(set == null){
                set = new HashSet<String>();
                courseByStudent.put(stuName, set);
            }
            set.add(courseName);
        }
        //
        System.out.format("%-20s | %-15s | %-15s\n",
                "Student", "Course", "Total");
        for(Map.Entry<String, Set<String>> entry : courseByStudent.entrySet()){
            String stuName = entry.getKey();
            int totalCourse = entry.getValue().size();
            String displayCourse = firstCourseByStudent.get(stuName);
            System.out.format("%-20s | %-15s | %-15s\n",
                stuName, displayCourse, totalCourse);
        } 
    }
    
    // Print report
    public static void printReport2(ArrayList<Student> ls){
        // check empty
        if(ls.isEmpty()){
            System.out.println("List empty!");
            return;
        }
        Map<String, Set<String>> courseByStudent = new HashMap<>();
        Map<String, String> firstCourseByStudent = new HashMap<>();
        for(Student s : ls){
            String stuName = s.getStudentName();
            String courseName = s.getCourseName();
            if(!firstCourseByStudent.containsKey(stuName)){
                firstCourseByStudent.put(stuName, courseName);
            }
            Set<String> set = courseByStudent.get(stuName);
            if(set == null){
                set = new HashSet<String>();
                courseByStudent.put(stuName, set);
            }
            set.add(courseName);
        }
        //
        System.out.format("%-20s | %-15s | %-15s\n",
                "Student", "Course", "Total");
        for(Map.Entry<String, Set<String>> entry : courseByStudent.entrySet()){
            String stuName = entry.getKey();
            String courseName = firstCourseByStudent.get(stuName);
            int total = entry.getValue().size();
            System.out.format("%-20s | %-15s | %-15s\n",
                stuName, courseName, total);
        }
    }
    
    // print report
    public static void printReport(ArrayList<Student> ls){
        if(ls.isEmpty()){
            System.err.println("List is empty!");
            return;
        }
        Map<String, Set<String>> courseByStudent = new HashMap<String, Set<String>>();
        Map<String, String> firstCourseByStudent = new HashMap<String, String>();
        //
        for(Student s : ls){
            String stuName = s.getStudentName();
            String courseName = s.getCourseName();
            // 
            if(!firstCourseByStudent.containsKey(stuName)){
                firstCourseByStudent.put(stuName, courseName);
            }
            // 
            Set<String> set = courseByStudent.get(stuName);
            if(set == null){
                set = new HashSet<String>();
                courseByStudent.put(stuName, set);
            }
            set.add(courseName);
        }
        System.out.format("%-20s | %-15s | %-15s\n",
                "Student", "Course", "Total");
        for(Map.Entry<String, Set<String>> entry : courseByStudent.entrySet()){
            String stuName = entry.getKey();
            String courseName = firstCourseByStudent.get(stuName);
            int total = entry.getValue().size();
            System.out.format("%-20s | %-15s | %-15s\n",
                stuName, courseName, total);
        }
    }
}
