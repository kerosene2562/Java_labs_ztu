package com.education.ztu;

public class CheckPass {
    public static boolean checkCredentials(String login, String password, String confirmPassword)
    {
        try
        {
            if(!checkInput(login))
                throw new WrongLoginException("wrong login");

            if(!checkInput(password) || !checkInput(confirmPassword) || !password.equals(confirmPassword))
                throw new WrongPasswordException("wrong password!");
        }
        catch(WrongLoginException | WrongPasswordException e)
        {
            System.err.println(e);
            return false;
        }
        catch(Exception e)
        {
            System.err.println(e);
            return false;
        }
        return true;
    }

    private static boolean checkInput(String login)
    {
        String regex = "^[a-zA-Z0-9_]+$";
        return login.length() < 20 && login.matches(regex);
    }
}
