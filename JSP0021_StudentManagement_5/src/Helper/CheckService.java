/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Helper;

import java.util.ArrayList;
import Entity.*;

/**
 *
 * @author Admin
 */
public class CheckService {
    
    // Method check student exist
//    public static boolean checkStudentExist1(ArrayList<Student> ls,
//            String id, String studentName, String semester, String courseName)
    public static boolean checkStudentExist(ArrayList<Student> ls,
            String id, String studentName, String semester, String courseName){
        for(Student s : ls){
            if(id.equalsIgnoreCase(s.getId())
                    && studentName.equalsIgnoreCase(s.getStudentName())
                    && semester.equalsIgnoreCase(s.getSemester())
                    && courseName.equalsIgnoreCase(s.getCourseName())){
                return false;
            }
        }
        return true;
    }
    
    // Method check report exist
    public static boolean checkReportExist(ArrayList<Report> lr,
            String name, String course, int total){
        for(Report r : lr){
            if(name.equalsIgnoreCase(r.getStudentName())
                    && course.equalsIgnoreCase(r.getCourseName())
                    && total == r.getTotalCourse()){
                return false;
            }
        }
        return true;
    }
    
    // Method check id and name exist
    public static boolean checkIdExist(ArrayList<Student> ls,
            String id, String studentName){
        for(Student s : ls){
            if(id.equalsIgnoreCase(s.getId())
                    && !studentName.equalsIgnoreCase(s.getStudentName())){
                return false;
            }
        }
        return true;
    }
    
    // Method check user change
    public static boolean checkChangeInformation(Student s,
            String id, String studentName, String semester, String courseName){
            if(id.equalsIgnoreCase(s.getId())
                    && studentName.equalsIgnoreCase(s.getStudentName())
                    && semester.equalsIgnoreCase(s.getSemester())
                    && courseName.equalsIgnoreCase(s.getCourseName())){
                return false;
            }
        return true;
    }
}
