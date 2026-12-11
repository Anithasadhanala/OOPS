package org.jarwar.Basics.SOLID;

/*

Library Management for Single Responsibility Principle----------

One Library class currently:

    Add books
    Issue books
    Return books
    Calculate fine
    Send overdue email
    Save transaction
 */


public class SingleResPrinciple {
}

// main class for library
class LibraryManagement{
    
    private String bookName;

    public void addBooks(String bookName){

    }

    public void issueBook(String bookName){

    }

    public void returnBook(String bookName){

    }

}

// class for EmailService
class EmailService{

    public void sendEmail(String emailTitle, String emailContent) {
    }
}

// class for calculations
class Calculations{
    public void calculateFine(){

    }
}

// class for transactionRepository
class TransactionRepository{
    public void saveTransaction(){

    }
}

