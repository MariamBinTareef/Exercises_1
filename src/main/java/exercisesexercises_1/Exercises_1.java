

package exercisesexercises_1;

import static exercisesexercises_1.Fan.FAST;
import static exercisesexercises_1.Fan.MEDIUM;
import static exercisesexercises_1.Fan.SLOW;
import java.util.Scanner;


public class Exercises_1 {

    public static void main(String[] args) {
          Scanner in = new Scanner (System.in);

        //Exercise 1: The Rectangle Class
        System.out.println("Rectangle Class");
        System.out.println("First Rectangle :");
         Rectangle r1 = new Rectangle(4, 40);
         System.out.println(r1.toString());
        System.out.println("Second Rectangle :"); 
         Rectangle r2 = new Rectangle(3.5, 35.9);
         System.out.println(r2.toString());
         
    //----------------------------- 
        //Exercise 7: The Account Class
        System.out.println("-------------- \nAccount Class");
        Account a= new Account(1122, 20000);
        a.setAnnualInterestRate(4.5);
        a.withdraw(2500);
        a.deposit(3000);
        System.out.println("Account{" +"id=" + a.getId() + 
                ", Balance=" + a.getBalance() +
                ", Monthly Interest=" + a.getMonthlyInterest() +
                ", Date Created=" + a.getDateCreated()+
                '}');

    //----------------------------- 
        //Exercise 8: The Fan Class
        System.out.println("-------------- \nFan Class");
        System.out.println("First Fan Object");
        Fan f1 = new Fan(FAST, 10, "yellow", true);
        System.out.println(f1.toString());
        
        System.out.println("Second Fan Object");
        Fan f2 = new Fan(MEDIUM, 5, "blue", false);
        System.out.println(f2.toString());

    //----------------------------- 
        //Exercise 11: The Linear Equation Class
        System.out.println("-------------- \nLinearEquation Class");
        System.out.println("Enter a,b,c,d,e and f");
        LinearEquation L = new LinearEquation(in.nextDouble(),in.nextDouble(),in.nextDouble(),in.nextDouble(),in.nextDouble(),in.nextDouble());
        if(!L.isSolvable())
            System.out.println("The equation has no solution.");
        else {
            System.out.println("X= "+L.getX());
            System.out.println("Y= "+L.getY());
        }
    }
}
