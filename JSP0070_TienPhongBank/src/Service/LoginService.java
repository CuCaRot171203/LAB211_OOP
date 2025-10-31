/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Service;

import java.util.Locale;
import java.util.ResourceBundle;

/**
 *
 * @author Admin
 */
public class LoginService {
    // Login system
    private void loginSystem(Locale locale){
        CheckInput checkInput = new CheckInput();
        ResourceBundle handleLanguague = ResourceBundle.getBundle("Languague.lang", locale);
        CatpchaService captchaService = new CatpchaService();
        
        String account = checkInput.getAccountNumber(handleLanguague.getString("accountNumber"), 
                handleLanguague.getString("inputAccountError"));
        String password = checkInput.getPassword(handleLanguague.getString("password"), 
                handleLanguague.getString("inputPasswordError"));
        captchaService.checkCaptcha(handleLanguague.getString("captcha")
                , handleLanguague.getString("captchaError")
                , handleLanguague.getString("inputCaptcha"));
        
        boolean checkAccount = checkInput.checkAccountNumber(account);
        boolean checkPassword = checkInput.checkPassword(account, password);
        
        if(checkAccount && checkPassword){
            System.out.println(handleLanguague.getString("loginSuccess"));
        } else {
            System.out.println(handleLanguague.getString("loginFail"));
        }
    }
    
    // Check in case true Vietnamese
    public void VietnameseSystem(){
        Locale Vietnam = new Locale("vi", "VN");
        loginSystem(Vietnam);
    }
    
    public void EnglishSystem(){
        Locale US = new Locale("en", "US");
        loginSystem(US);
    }
}
