package org.example;
import javax.swing.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
//Random rand = new Random();

public class Main {



    public static void main(String[] args) {

        Scanner input =new Scanner(System.in);
        Scanner input_pass =new Scanner(System.in);

        //Q1 select the largest  between three number
        System.out.println("\nselect the largest  between three number");
        System.out.println("Input the first number");
        int number1 =input.nextInt();
        System.out.println("Input the second number");
        int number2 =input.nextInt();
        System.out.println("Input the third number");
        int number3 =input.nextInt();
        System.out.println("The largest number is "+check_numbers(number1,number2,number3));

        //Q2 Check what if the number is positive or negative or zero
        System.out.println("\nQ2 Check what if the number is positive or negative or zero");
        System.out.println("Input any number");
        int number =input.nextInt();
        System.out.println("The number is "+pos_nag(number));


        //Q3 Check what if the password is valid or not
        System.out.println("\nQ3 Check what if the password is valid or not");
        System.out.println("1-A password must have at least eight characters.");
        System.out.println("2-A password consist of only letters and digits.");
        System.out.println("3-A password must contain at least two digits.");

        System.out.println("\nInput password (You are agreeing to The above Terms and Condition.): ");
        String pass =input_pass.nextLine();

        System.out.printf("Password is "+check_pass(pass) +" "+pass);


    }
    public static int check_numbers(int num1 , int num2 , int num3){
        if(num1>num2 && num1>num3)
            return num1;
        else if (num2>num1 && num2>num3)
            return num2;
        else
            return num3;
    }

    public static String pos_nag(int number){
        if(number >0)
            return "Positive ";
        else if(number<0)
            return "nagetive ";
        else
            return "zero";
    }

    public static String check_pass(String pass) {

        if (pass.length() < 8)
            return "invalid";

        int digitCount = 0;

        for (int i = 0; i < pass.length(); i++) {
            char ch = pass.charAt(i);

            if (!Character.isLetterOrDigit(ch)) {
                return "invalid";
            }

            if (Character.isDigit(ch)) {
                digitCount++;
            }
        }

        if (digitCount >= 2) {
            return "valid";
        } else {
            return "invalid";
        }
    }

}