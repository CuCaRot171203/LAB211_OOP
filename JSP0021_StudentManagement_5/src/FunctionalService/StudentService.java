/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package FunctionalService;

import Entity.*;
import Helper.*;
import com.sun.corba.se.spi.orbutil.fsm.Input;
import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author Admin
 */
public class StudentService {
    
    // Method get list student by name
    public static ArrayList<Student> listStudentByName1(ArrayList<Student> ls){
        ArrayList<Student> listStudentByName = new ArrayList<>();
        String name = InputService.getString("Enter name: ");
        for(Student s : ls){
            if(s.getStudentName().contains(name)){
                listStudentByName.add(s);
            }
        }
        return listStudentByName;
    }
    
    // Method get list student by id
    public static ArrayList<Student> listStudentByID1(ArrayList<Student> ls, String id){
        ArrayList<Student> listStudentByID = new ArrayList<>();
        for(Student s : ls){
            if(s.getId().equalsIgnoreCase(id)){
                listStudentByID.add(s);
            }
        }
        return listStudentByID;
    }
    
    // Method get student to update or delete
    public static Student getStudentByList1(ArrayList<Student> ls){
        System.out.println("List student found: ");
        int count = 1;
        System.out.format("%-10s%-25s%-15s%-15s\n",
                "Number", "Student Name", "Semester", "Course Name");
        for(Student s : ls){
            System.out.format("%-10s%-25s%-15s%-15s\n",
                    count, s.getStudentName(),
                    s.getSemester(), s.getCourseName());
            count++;
        }
        int choice = InputService.getIntInRange("Enter Choice: ", "Input must be in range!", 1, ls.size());
        return ls.get(choice - 1);
    }
    
    // Method add student
    public static void createStudent1(int count, ArrayList<Student> ls){
        // check less than 10
        if(count >= 10){
            if(InputService.getInputYN("Do you want to add student? (Y/N): " )){
                return;
            }
        }
        // loop until true
        while (true) {            
            String id = InputService.getString("ID: ");
            String stuName = InputService.getString("Name: ");
            // check exist
            if(!CheckService.checkIdExist(ls, id, stuName)){
                System.err.println("ID have exist student!");
                continue;
            }
            // If pass ID check then pass to new service
            String stuSemester = InputService.getString("Semester: ");
            String stuCourseName = InputService.getCourseName("Course Name: ");
            // check stu exist
            if(CheckService.checkStudentExist(ls, id, stuName, stuSemester, stuCourseName)){
                ls.add(new Student(id, stuName, stuSemester, stuCourseName));
                count++;
                System.err.println("Add student successful!");
                return;
            }
            System.err.println("Duplicate!!!");
        }
    }
    
    // Method find and sort
    public static void findAndSort1(ArrayList<Student> ls){
        // check empty
        if(ls.isEmpty()){
            System.err.println("List empty!!!");
            return;
        }
        ArrayList<Student> listStudentFindByName = listStudentByName(ls);
        // check list empty
        if(listStudentFindByName.isEmpty()){
            System.err.println("Not exist!!!");
        } else {
            Collections.sort(listStudentFindByName);
            System.out.format("%-25s%-15s%-15s\n",
                    "Student Name", "Semester", "Course Name");
            for(Student s : listStudentFindByName){
                s.print();
            }
        }
    }
    
    // Method delete student
    public static void updateOrDelete1(int count, ArrayList<Student> ls){
        // check empty
        if(ls.isEmpty()){
            System.err.println("List empty!!!");
            return;
        }
        String id = InputService.getString("ID: ");
        ArrayList<Student> listStudentFindByID = listStudentByID(ls, id);
        // check empty
        if(listStudentFindByID.isEmpty()){
            System.err.println("Not found!!");
            return;
        } else {
            Student student = getStudentByList(listStudentFindByID);
            // Check user want to U or D
            if(InputService.getInputUD("Do you want to update(U) or delete(D)?")){
                String studentId = id;
                String studentName = InputService.getString("Student Name: ");
                String studentSemester = InputService.getString("Semester: ");
                String studentCourseName = InputService.getCourseName("Course name: ");
                // check change
                if(!CheckService.checkChangeInformation(student, id, id, studentId, id)){
                    System.err.println("Nothing change!!!");
                }
                // check student exist
                if(!CheckService.checkStudentExist(ls, studentId, studentName, studentSemester, studentCourseName)){
                    student.setId(studentId);
                    student.setStudentName(studentName);
                    student.setSemester(studentSemester);
                    student.setCourseName(studentCourseName);
                    System.err.println("Update successful!");
                }
                return;
            } else {
                ls.remove(student);
                count--;
                System.err.println("Delete success!");
                return;
            }
        }
    }
    
    // Method get list student by name
    public static ArrayList<Student> listStudentByName(ArrayList<Student> ls){
        String name = InputService.getString("Enter name: ");
        ArrayList<Student> listStudentByName = new ArrayList<>();
        for(Student s : ls){
            if(name.equalsIgnoreCase(s.getStudentName())){
                listStudentByName.add(s);
            }
        }
        return listStudentByName;
    }
    
    // Method get list student by id
    public static ArrayList<Student> listStudentByID(ArrayList<Student> ls, String id){
        ArrayList<Student> listStudentByID = new ArrayList<>();
        for(Student s : ls){
            if(id.equalsIgnoreCase(s.getId())){
                listStudentByID.add(s);
            }
        }
        return listStudentByID;
    }
    
    // Method get student to update or delete
    public static Student getStudentByList(ArrayList<Student> ls){
        System.out.println("List found: ");
        int count = 1;
        System.out.format("%-10s%-25s%-15s%-15s\n",
                "Number", "Student Name", "Semester", "Course Name");
        for(Student s : ls){
            System.out.format("%-10s%-25s%-15s%-15s\n",
                count, s.getStudentName(),
                s.getSemester(), s.getCourseName());
            count++;
        }
        int choice = InputService.getIntInRange("Enter choice: ", "Loi me may roi", 1, ls.size() - 1);
        return ls.get(choice - 1);
    }
    
    // Method add student
    public static void createStudent(int count, ArrayList<Student> ls){
        // check count >= 10
        if(count >= 10){
            if(InputService.getInputYN("Do you want to continue?")){
                return;
            }
        }
        // loop until true
        while (true) {            
            String id = InputService.getString("ID: ");
            String name = InputService.getString("Name: ");
            // check exist
            if(!CheckService.checkIdExist(ls, id, name)){
                System.err.println("ID have exist student!");
                continue;
            }
            // if pass
            String semester = InputService.getString("Semester: ");
            String courseName = InputService.getCourseName("Course name: ");
            // check stu exist
            if(CheckService.checkStudentExist(ls, id, name, semester, courseName)){
                ls.add(new Student(id, name, semester, courseName));
                count++;
                System.err.println("Add student successful! ");
                break;
            }
            System.err.println("Duplicate!!!");
        }
    }
    
    // Method find and sort
    public static void findAndSort(ArrayList<Student> ls){
        // check list empty
        if(ls.isEmpty()){
            System.err.println("List is empty!!");
            return;
        }
        ArrayList<Student> listFoundByName = listStudentByName(ls);
        if(listFoundByName.isEmpty()){
            System.err.println("Not founded!!!");
            return;
        } else {
            System.out.format("%-25s%-15s%-15s\n",
                    "Student Name", "Semester", "Course Name");
            for(Student s : listFoundByName){
                s.print();
            }
        }
    }
    
    // Method delete student
    public static void updateOrDelete(int count, ArrayList<Student> ls){
        // check empty
        if(ls.isEmpty()){
            System.err.println("List empty!!!");
            return;
        }
        String id = InputService.getString("ID: ");
        ArrayList<Student> listStudentFindByID = listStudentByID(ls, id);
        // check empty
        if(listStudentFindByID.isEmpty()){
            System.err.println("Not found!!");
            return;
        } else {
            Student student = getStudentByList(listStudentFindByID);
            // Check user want to U or D
            if(InputService.getInputUD("Do you want to update(U) or delete(D)?")){
                String studentId = id;
                String studentName = InputService.getString("Student Name: ");
                String studentSemester = InputService.getString("Semester: ");
                String studentCourseName = InputService.getCourseName("Course name: ");
                // check change
                if(!CheckService.checkChangeInformation(student, id, id, studentId, id)){
                    System.err.println("Nothing change!!!");
                }
                // check student exist
                if(!CheckService.checkStudentExist(ls, studentId, studentName, studentSemester, studentCourseName)){
                    student.setId(studentId);
                    student.setStudentName(studentName);
                    student.setSemester(studentSemester);
                    student.setCourseName(studentCourseName);
                    System.err.println("Update successful!");
                }
                return;
            } else {
                ls.remove(student);
                count--;
                System.err.println("Delete success!");
                return;
            }
        }
    }
}
