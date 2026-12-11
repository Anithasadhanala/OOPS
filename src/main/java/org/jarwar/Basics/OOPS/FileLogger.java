package org.jarwar.Basics.OOPS;

public class FileLogger extends Logger {

    public FileLogger(String message){
        super(message);
    }

    public void storeLog(){
        System.out.println("File Log is Stored in DB");
    }

    public void printLog(){
        System.out.println("File Log is printed : " + getMessage());
    }
}
