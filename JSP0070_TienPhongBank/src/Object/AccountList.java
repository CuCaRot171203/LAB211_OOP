/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Object;

import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class AccountList {
    // Database
    public ArrayList database(){
        ArrayList<Account> accountList = new ArrayList<>();
        accountList.add(new Account("0123456789", "123456ab"));
        accountList.add(new Account("0999999999", "123456ab"));
        accountList.add(new Account("0888888888", "123456ab"));
        
        return accountList;
    }
}
