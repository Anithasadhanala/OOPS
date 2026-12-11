package org.jarwar.Basics.OOPS;

public class DatabaseLogger extends Logger{

    public DatabaseLogger(String message){
        super(message);
    }

    public void storeLog(){
        System.out.println("DB Log is Stored in DB");
    }

    public void printLog(){
        System.out.println("DB Log is printed : " + getMessage());
    }
}
