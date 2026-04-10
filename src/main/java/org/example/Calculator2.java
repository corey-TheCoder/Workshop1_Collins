package org.example;
import java.util.Scanner;
public class Calculator2 {
    //passing Scanner reader
    public static void futureValueCalc(Scanner reader){
        System.out.println("Welcome to our Future Value Calculator:");
        System.out.println("Please enter the amount you would like to deposit:");
        double Pdeposit = reader.nextDouble();
        System.out.println("Please enter your annual interest rate:");
        double rintRateFuture = reader.nextDouble();
        System.out.println("Please the number of years you will earn interest");
        double yearsInterest = reader.nextDouble();

        //multiple varibles to save time
        // P = Pdeposit
        //r = rintRateFuture
        //double ndailyCompRate = (rintRateFuture / 365);
        double n = 365;
        //t = yearsInterest
        double decRate = (rintRateFuture / 100);
        double body = 1 + (decRate /n);
        double exponent = n * yearsInterest;
        double fin = Math.pow(body, exponent);
        double fV = Pdeposit * fin;
        double totalIntEarned = fV - Pdeposit;
        System.out.println("Your Future Value will be: " + fV + " and your Total Interest" +
                "Earned is: " + totalIntEarned);
    }
}
