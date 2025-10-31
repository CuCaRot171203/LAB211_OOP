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
public class Main {
    public static void main(String[] args) {
        ArrayList<Contact> lc = new ArrayList<>();
        lc.add(new Contact(1, "Iker Casillas", "Star", "Spain", "1234567890", "Iker", "Casillas"));
        lc.add(new Contact(2, "John Terry", "Star", "England", "1234567890", "John", "Terry"));
        lc.add(new Contact(3, "Raul Gonzalez", "Star", "Spain", "1234567890", "Raul", "Gonzalez"));
        
        // loop until user want to exit
        while(true){
            int choice = Manager.menu();
            switch(choice){
                case 1:
                    Manager.addContact(lc);
                    break;
                case 2:
                    Manager.displayAll(lc);
                    break;
                case 3:
                    Manager.deleteContact(lc);
                    break;
                case 4:
                    return;
            }
        }
    }
}
