package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println( "Enter the first number" );
        double firstNumber = Double.parseDouble(scanner.nextLine());

        System.out.println("Enter the operator (+, -, *, /)");
        String operator = scanner.nextLine();

        System.out.println( "Enter the second number" );
        double  secondNumber = Double.parseDouble(scanner.nextLine());



    }


    private void Operate(double firstNumber, double secondNumber, String operator) {
        if (secondNumber == 0 && operator.equals("/")) {
            System.out.println("fuck you, you cant divide by zero");

        }else{
            double result = firstNumber;
        }

    }




}