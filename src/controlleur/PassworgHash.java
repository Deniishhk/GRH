/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlleur;

import org.mindrot.jbcrypt.*;

/**
 *
 * @author itel
 */
public class PassworgHash {
    public static String hasher(String password){
        return BCrypt.hashpw(password,BCrypt.gensalt(10));
    }
    public static boolean checker(String password,String mot){
        return BCrypt.checkpw(password, mot);
    }
}
