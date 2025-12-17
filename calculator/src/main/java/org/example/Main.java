package org.example;

import org.example.exception.InvalidInputException;

import java.util.Scanner;

public class Main {
    private static final Calculator calculator = new Calculator();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the Calculator!");

        while (true) {
            try {
                System.out.println("\nSelect operation:");
                System.out.println("1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");
                System.out.println("5. Square Root");
                System.out.println("6. Exit");
                System.out.print("Enter your choice (1-6): ");

                int choice = Integer.parseInt(scanner.nextLine());

                if (choice == 6) {
                    System.out.println("Thank you for using the Calculator!");
                    break;
                }

                performOperation(choice);

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number for your choice.");
            } catch (ArithmeticException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: An unexpected error occurred - " + e.getMessage());
            } finally {
                System.out.println("Request handling completed.");
            }
        }

        scanner.close();
    }

    private static void performOperation(int choice) throws InvalidInputException {
        double num1, num2, result;

        switch (choice) {
            case 1:
                System.out.print("Enter first number: ");
                num1 = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter second number: ");
                num2 = Double.parseDouble(scanner.nextLine());
                result = calculator.add(num1, num2);
                System.out.println("Result: " + num1 + " + " + num2 + " = " + result);
                break;

            case 2:
                System.out.print("Enter first number: ");
                num1 = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter second number: ");
                num2 = Double.parseDouble(scanner.nextLine());
                result = calculator.subtract(num1, num2);
                System.out.println("Result: " + num1 + " - " + num2 + " = " + result);
                break;

            case 3:
                System.out.print("Enter first number: ");
                num1 = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter second number: ");
                num2 = Double.parseDouble(scanner.nextLine());
                result = calculator.multiply(num1, num2);
                System.out.println("Result: " + num1 + " * " + num2 + " = " + result);
                break;

            case 4:
                System.out.print("Enter first number: ");
                num1 = Double.parseDouble(scanner.nextLine());
                System.out.print("Enter second number: ");
                num2 = Double.parseDouble(scanner.nextLine());
                result = calculator.divide(num1, num2);
                System.out.println("Result: " + num1 + " / " + num2 + " = " + result);
                break;

            case 5:
                System.out.print("Enter number for square root: ");
                num1 = Double.parseDouble(scanner.nextLine());
                result = calculator.squareRoot(num1);
                System.out.println("Result: √" + num1 + " = " + result);
                break;

            default:
                System.out.println("Invalid choice. Please select 1-6.");
        }
    }
}
