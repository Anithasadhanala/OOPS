package org.jarwar.Basics.OOPS;


public class LoggerService {

    private String logType;
    private String logMessage;

    public LoggerService(String logType, String logMessage){
        this.logType = logType;
        this. logMessage = logMessage;
    }

    public void log() {
        ILogger logger;

        if (logType.equals("Console")) {
            logger = new ConsoleLogger(logMessage);
        } else if (logType.equals("File")) {
            logger = new FileLogger(logMessage);
        } else if (logType.equals("Database")) {
            logger = new DatabaseLogger(logMessage);
        } else {
            throw new IllegalArgumentException("type did not match any logger!");
        }


        logger.storeLog();
        logger.printLog();
    }
}
