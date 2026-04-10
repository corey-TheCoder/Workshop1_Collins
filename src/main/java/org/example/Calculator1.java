package org.example;

import java.util.Scanner;

public class Calculator1 {
    //I have experience with methods, not sure if it's good or bad if I can't unsee the use of it here
    // passing the Scanner reader into the methods so I dont need to reinitialize.. is that a word?
    public static void mortCalc(Scanner reader){
        System.out.println("Welcome to our Mortgage Calculator");
        System.out.println("Please enter your principle amount:");
        double principle = reader.nextDouble();
        System.out.println("Please enter your interest rate:");
        double annRate = reader.nextDouble();
        System.out.println("Please enter the length of your loan:");
        double loanLength = reader.nextDouble();

        //this equation is crazy. making multiple variables
        //month interest rate
        double rMonthlyInt = (annRate/12) / 100;//check
        //number of monthly payments
        double nMonthPayments = (loanLength*12);//check
        //the repetitive (1+r)
        double thatPart = (1 + rMonthlyInt);
        //then I raise it to the n Power
        double finalPart = Math.pow(thatPart,  nMonthPayments);
        //numerator
        double numerator = rMonthlyInt * finalPart;
        //denom
        double denominator = finalPart - 1;
        //Monthly payment hopefully
        double monthlyPayment = principle * (numerator / denominator);
        //System.out.println(monthlyPayment);
        double totalInt = (monthlyPayment * nMonthPayments) - principle;

        System.out.println("Your expected monthly rate would be: " + monthlyPayment);
        System.out.println("Your total interest rate would be: " + totalInt);
    }

}
