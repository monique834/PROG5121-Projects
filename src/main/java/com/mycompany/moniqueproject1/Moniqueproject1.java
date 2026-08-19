/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.moniqueproject1;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 *
 * @author moniq
 */
public class Moniqueproject1 {

    public static void main(String[] args) {
        //System.out.println("My name is mo"); i have now commentted out line 14 from my code
import java.util.Scanner;

/**
 * ICE Task 2 - Methods in Java
 * This program prompts the user to enter two numbers and performs calculations
 * using methods for sum and average.
 * 
 * @author Your Name
 * @version 1.0
 * @date 2026-08-19
 */
public class IceTask2 

    /**
     * Question 1.1: Method to calculate the sum of two integers
     * 
     * @param num1 The first integer number
     * @param num2 The second integer number
     * @return The sum of num1 and num2
     */
    public static int calculateSum(int num1, int num2) {
        return num1 + num2;
    }

    /**
     * Question 1.4: Method to calculate the average of two integers
     * The average is calculated as a double to maintain precision
     * 
     * @param num1 The first integer number
     * @param num2 The second integer number
     * @return The average of num1 and num2 as a double
     */
    public static double calculateAverage(int num1, int num2) {
        return (num1 + num2) / 2.0;
    }

    /**
     * Main method - Entry point of the application
     * Prompts user for input, calls calculation methods, and displays results
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Question 1.2: Prompt user to enter two numbers
        System.out.print("Enter the first number: ");
        int firstNumber = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int secondNumber = scanner.nextInt();

        // Question 1.3: Call the sum method and display the result
        int sum = calculateSum(firstNumber, secondNumber);
        System.out.println("The sum of " + firstNumber + " and " + secondNumber + " is: " + sum);

        // Question 1.4: Call the average method and display the result
        double average = calculateAverage(firstNumber, secondNumber);
        System.out.println("The average of " + firstNumber + " and " + secondNumber + " is: " + average);

        // Close the scanner to prevent resource leak
        scanner.close();

        // Question 1.5: Comments and proper formatting are applied throughout the code

    }

}  
