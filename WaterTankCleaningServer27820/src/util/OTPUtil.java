/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.security.SecureRandom;

/**
 *
 * @author Mugabo
 */
public class OTPUtil {
    
    private static final SecureRandom random = new SecureRandom();

    public static String generateOTP() {

        int otp = 100000 + random.nextInt(900000);

        return String.valueOf(otp);
    }
    
}
