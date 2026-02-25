
package exercisesexercises_1;

import java.util.Date;


public class Account {
    
    private int id;
    private double balance;
    private double annualInterestRate;
    private Date dateCreated;


    //---------------------
    //Constructor:

    public Account() {
        this.id = 0;
        this.balance = 0;
        this.annualInterestRate = 0;
        this.dateCreated = new Date();
    }

    public Account(int id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    
    //---------------------
    //Getters:

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    
    //---------------------
    //Setters:

    public void setId(int id) {
        this.id = id;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate/100;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }
        
    //---------------------
    //Methods:

    public double getMonthlyInterestRate() {
        return annualInterestRate/12.0;
    }
    
    public double getMonthlyInterest() {
        return balance* getMonthlyInterestRate();
    }
    
    public void withdraw(double amount) {
        if (balance >= amount)
            this.balance = balance - amount;
        else
            System.out.println("Declined");
    }
    
    public void deposit(double amount) {
            this.balance = balance + amount;
    }
}
