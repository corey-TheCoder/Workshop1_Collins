package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        String repeat = "Y";
        while(repeat.equals("Y")) {
            System.out.println("Welcome to Bank of America");
            System.out.println("1.) Mortgage Calculator");
            System.out.println("2.) Future Value");
            System.out.println("3.) Present Value");
            System.out.println("Which calculator would you like to use today: (choose a number):");
            //user input
            int calChoice = reader.nextInt();
            //Calling each calc
            if (calChoice == 1) {
                //Method for Mortgage Calculator calc1
                //checking the method call as i create it
                Calculator1.mortCalc(reader);
            } else if (calChoice == 2) {
                //Method for Future Value Calculator calc2
                Calculator2.futureValueCalc(reader);
            } else if (calChoice == 3) {
                //Method for Present Value calc3
                Calculator3.presentValue(reader);
            } else {
                //Defensive Code
                System.out.println("Sorry.. our systems did not recognize that input.");
            }
            System.out.println("Would you like to try again? (Y)es or (N)o?");
            reader.nextLine();
            repeat = reader.nextLine().toUpperCase();
        }
        System.out.println("---------------------------------------------");
        System.out.println("---------------------------------------------");
        System.out.println("--------------Enjoy your day :D--------------");
        System.out.println("---------------------------------------------");
        System.out.println("---------------------------------------------");
    }
}