package com.pluralsight;

import java.security.Key;
import java.time.Year;
import java.util.Scanner;
import java.util.Timer;

public class Main {
    public static void main(String[] args) {
        Scanner Keyboard = new Scanner(System.in);

        System.out.println("1: Mortgage Calculator \n2: Future Value \n3: Present Value \nPlease Enter in calculator Type (Number): ");
        int chosen = Keyboard.nextInt();

        System.out.println("Money: ");
        double amount = Keyboard.nextDouble();

        System.out.println("Interest rate (Ex. 5.25% = 5.25): ");
        double interestRate = Keyboard.nextDouble()/ 100;

        System.out.println("Time (Years):");
        double time = Keyboard.nextDouble();

        if (chosen == 1) {
            mortgageCalcucaltor(amount, interestRate, time);
        } else if (chosen == 2) {
            futureValue(amount, interestRate, time);
        } else if (chosen == 3) {
            presentValue(amount, interestRate, time);
        }
    }

    public static void mortgageCalcucaltor(double amount, double interestRate, double time) {
        double monthlyPayment = amount * (interestRate * (Math.pow(1 + (interestRate / 12), 12 * time)) / ((Math.pow(1 + (interestRate / 12), 12 * time)) - 1));
        double totalInterest =  (monthlyPayment * time) - amount;

        System.out.printf("A $%.2f loan at %.3f%% interest for %.0f year/s would have a $%.2f/mo payment with a interest of $%.2f", amount, interestRate * 100, time, monthlyPayment / 12, totalInterest);
    }

    public static void futureValue(double amount, double interestRate, double time) {
        double earnedAmount = amount * Math.pow((1 + (interestRate / 365)), 365 * time);
        double totalInterestEarned = earnedAmount - amount;

        System.out.printf("If you deposit $%.2f in a CD that earns %.2f%% interest \nand matures in %.0f years, your CD's ending balance \nwill be $%.2f and you would have earned $%.2f in interest", amount, interestRate * 100, time, earnedAmount, totalInterestEarned);
    }

    public static void presentValue(double amount, double interestRate, double time) {

        double expectedAmount = amount * (1 - (1 / Math.pow(1 + interestRate, time))) / interestRate * (1 + interestRate);
        System.out.printf("To fund and annuity that pays $%.2f monthly for %.0f years \nand earns and expected %.3f%% interest you would need to invest \n$%.2f today", amount, time, interestRate * 100, expectedAmount);
    }
}
