/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Service;

import java.util.Random;

/**
 *
 * @author Admin
 */
public class CatpchaService {
    public String finalCaptcha = "";
    
    // create captcha
    public String createCaptcha(){
        String data = "";
        
        for(char c = 'a'; c <= 'z'; c++){
            data += c;
        }
        for(char c = 'A'; c <= 'Z'; c++){
            data += c;
        }
        for(char c = '0'; c <= '9'; c++){
            data += c;
        }
        
        do {            
            String captcha = "";
            
            boolean haveLowerChar = false;
            boolean haveUpperChar = false;
            boolean haveDigit = false;
            
            // loop to generate
            for (int i = 0; i < 5; i++) {
                Random random = new Random();
                int index = random.nextInt(data.length());
                char newChar = data.charAt(index);
                
                // condition check
                if(newChar >= 'a' && newChar <= 'z'){
                    haveLowerChar = true;
                } else {
                    if(newChar >= 'A' && newChar <= 'Z'){
                        haveUpperChar = true;
                    } else {
                        haveDigit = true;
                    }
                }
                captcha += newChar;
            }
            
            // check value
            if(haveDigit && haveLowerChar && haveUpperChar){
                finalCaptcha = captcha;
                break;
            } else {
                continue;
            }
        } while (true);
        return finalCaptcha;
    }
    
    // Method to handle captcha
    public void checkCaptcha(String captcha, String captchaFail, String inputCaptcha){
        CheckInput checkInput = new CheckInput();
        do {            
            String newCaptcha = createCaptcha();
            System.out.println(captcha + newCaptcha);
            String captchaInput = checkInput.getCaptcha(inputCaptcha, captchaFail);
            
            // check captcha
            if(newCaptcha.equals(captchaInput)){
                return;
            } else {
                System.err.println(captchaFail);
            }
        } while (true);
    }
}
