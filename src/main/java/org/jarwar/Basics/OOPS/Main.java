package org.jarwar.Basics.OOPS;


public class Main {
    public static void main(String[] args) {
        LoggerService service = new LoggerService("Console", "Debug Line 143!!!");
        service.log();
    }

    // cd C:\Users\SaiAnitha.Sadhanla\src\JARWAR
    // javac -d target\classes src\main\java\org\jarwar\Basics\OOPS\*.java
    // java -cp target\classes org.jarwar.Basics.OOPS.Main


    // without any .class files
    // cd C:\Users\SaiAnitha.Sadhanla\src\JARWAR
    // mvn -q clean compile exec:java "-Dexec.mainClass=org.jarwar.Basics.OOPS.Main"
}
