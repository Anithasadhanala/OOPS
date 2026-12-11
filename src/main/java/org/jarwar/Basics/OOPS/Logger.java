package org.jarwar.Basics.OOPS;

abstract public class Logger implements  ILogger{

    private final String message;

    public Logger(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }

    abstract public void storeLog();
    abstract public void printLog();
}
