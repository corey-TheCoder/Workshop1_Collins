package org.example;
import java.util.Scanner;

public class Calculator3 {
    public static void presentValue(Scanner reader){
        System.out.println("Welcome to out Present Value Calculator");
        System.out.println("Please enter your monthly payout:");
        //pmt
        double pmt = reader.nextDouble();
        System.out.println("Please enter your expected interest rate");
        //(r)to be divided by 12 for monthly then by 100 for decimal
        double annual = reader.nextDouble();
        System.out.println("Please enter the years to pay out:");
        //(n)to be multiplied by 12 for the monthly payments
        double yearPayOut = reader.nextDouble();


        double r = (annual / 12) / 100;
        double n = (yearPayOut * 12);
        double start = ( 1 + r);
        double exponent = (-n);
        double numerator = Math.pow(start, exponent);
        double subtraction = ( 1 - numerator);
        double division = (subtraction / r);
        double pV = pmt * division;

        System.out.println("Your present value of the annuity is: " + pV);

    }
}
