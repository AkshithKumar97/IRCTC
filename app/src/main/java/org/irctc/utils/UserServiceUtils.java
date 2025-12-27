package org.irctc.utils;

import org.mindrot.jbcrypt.BCrypt;

public class UserServiceUtils {

    public String bCryptPassword(String planeText){
        return BCrypt.hashpw(planeText,BCrypt.gensalt());
    }

    public boolean checkPassword(String planeText, String hashPassword){
        return BCrypt.checkpw(planeText,hashPassword);
    }
}
