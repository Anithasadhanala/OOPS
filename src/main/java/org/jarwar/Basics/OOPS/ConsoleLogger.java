package org.jarwar.Basics.OOPS;

public class ConsoleLogger extends Logger{

    public ConsoleLogger(String message){
        super(message);
    }

    public void storeLog(){
        System.out.println("Console Log is Stored in DB");
    }

    public void printLog(){
        System.out.println("Console Log is printed : " + getMessage());
    }
}
