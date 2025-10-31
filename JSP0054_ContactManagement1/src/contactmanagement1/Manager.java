/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package contactmanagement1;

import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Manager {
    
    // Method display menu
    public static int menu(){
        System.out.println("1. Add a contact.");
        System.out.println("2. Display all contact.");
        System.out.println("3. Delete a contact.");
        System.out.println("4. Exit.");
        System.out.print("Enter your choice: ");
        int choice = Validation.checkInputIntLimit(1, 4);
        return choice;
    }
    
    // Method split first name from full name
    private static String getFirstName(String fullName){
        fullName = fullName.trim();
        int spaceIndex = fullName.indexOf(" ");
        if(spaceIndex == -1){
            return fullName;
        }
        return fullName.substring(0, spaceIndex);
    }
    
    // Method split last name from full name
    private static String getLastName(String fullName){
        fullName = fullName.trim();
        int spaceIndex = fullName.indexOf(" ");
        if(spaceIndex == -1){
            return fullName;
        }
        return fullName.substring(spaceIndex + 1);
    }
    
    // Method allow user create contact
    public static void addContact(ArrayList<Contact> lc){
        int contactId = lc.isEmpty() ? 1 : lc.get(lc.size() - 1).getContactId() + 1;
        
        System.out.print("Enter full name: ");
        String fullName = Validation.checkInputString();
        
        // split first and last name from fullName
        String firstName = getFirstName(fullName);
        String lastName = getLastName(fullName);
        
        System.out.print("Enter group: ");
        String group = Validation.checkInputString();
        
        System.out.print("Enter address: ");
        String address = Validation.checkInputString();
        
        System.out.print("Enter phone: ");
        String phone = Validation.checkInputPhone();
        
        lc.add(new Contact(contactId, fullName, group, address, phone, firstName, lastName));
        System.err.println("Add successful.");
    }
    
    // Method to display all contact
    public static void displayAll(ArrayList<Contact> lc){
        System.out.printf("%-5s%-25s%-20s%-20s%-20s%-20s%-20s\n",
                        "Id", "Name", "First name", "Last name", "Group", "Address", "Phone");

        // Print information of contact from first to last of list contact
        for(Contact contact : lc){
            System.out.printf("%-5s%-25s%-20s%-20s%-20s%-20s%-20s\n",
                        contact.getContactId(), contact.getFullName(),
                        contact.getFirstName(), contact.getLastName(),
                        contact.getGroup(), contact.getAddress(), contact.getPhone());
        }
    }
    
    // Method get contact by id
    public static Contact getContactById(ArrayList<Contact> lc, int idDelete){
        for(Contact contact : lc){
            if(contact.getContactId() == idDelete){
                return contact;
            }
        }
        return null;
    }
    
    // Method to delete contact
    public static void deleteContact(ArrayList<Contact> lc){
        System.out.print("Enter id: ");
        int idDelete = Validation.checkInputInt();
        Contact contactDelete = getContactById(lc, idDelete);
        // check exist data
        if(contactDelete == null){
            System.err.println("Not found contact.");
            return;
        } else {
            lc.remove(contactDelete);
        }
        System.err.println("Delete successful.");
    }
}
