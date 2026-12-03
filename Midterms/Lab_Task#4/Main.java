import java.util.InputMismatchException;
import java.util.Scanner;

import MyPackage.MyClass;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        String printMenu = """
        \n----------------------------------------
                      MENU OPTIONS         
        ----------------------------------------
        [1] - Temperature Converter
        [2] - Even Number Checker
        [3] - Inches to Centimeter Converter
        [4] - Area of a Rectangle
        [5] - Add Range of Numbers
        [0] - Exit
        ----------------------------------------
        """;
        
        boolean isRetry = true;
        
        while (isRetry) {
            try {
                System.out.println(printMenu);

                System.out.print("Enter your Choice: ");
                int userChoice = scanner.nextInt();

                if (userChoice > 5) {
                    throw new InputMismatchException();
                }
                
                switch (userChoice) {
                    case 1 -> {
                        System.out.print("Enter celsius: ");

                        System.out.println("> Fahrenheit = " + MyClass.celsiusToFahrenheit(scanner.nextDouble()));
                    }
                    case 2 -> {
                        System.out.print("Enter number: ");

                        System.out.println("> The number is " + MyClass.isEven(scanner.nextInt()));
                    }
                    case 3 -> {
                        System.out.print("Enter inches: ");

                        MyClass.inchesToCmConverter(scanner.nextDouble());
                    }
                    case 4 -> {
                        System.out.print("Enter length: ");
                        int length = scanner.nextInt();
                        System.out.print("Enter width: ");
                        int width = scanner.nextInt();

                        System.out.println("> Area of the rectangle is: " + MyClass.computeAreaOfRectangle(length, width));
                    }
                    case 5 -> {
                        System.out.print("Enter starting number: ");
                        int startingNumber = scanner.nextInt();
                        System.out.print("Enter ending number: ");
                        int endingNumber = scanner.nextInt();
                        
                        System.out.println("> The sum of the number between " + startingNumber + " and " + endingNumber + " is: " + MyClass.addRangeOfNumbers(startingNumber, endingNumber));
                    }
                    case 0 -> {
                        System.out.println("> Goodbye!");
                        isRetry = false;
                    }
                }
            }
            catch (InputMismatchException e) {
                System.out.println("> Enter a valid input.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}
