package MyPackage;

public class MyClass {

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    public static String isEven(int number) {
        String evenOrOdd = (number % 2 == 0) ? "Even" : "Odd";
        return evenOrOdd;
    }

    public static void inchesToCmConverter(double inches) {
        System.out.println("> Centimeters = " + (inches * 2.4) + "cm");
    }

    public static double computeAreaOfRectangle(double length, double width) {
        return length * width;
    }

    public static int addRangeOfNumbers(int startingNumber, int endingNumber) {
        if (startingNumber >= endingNumber) {
            return startingNumber;
        }

        return startingNumber + addRangeOfNumbers(startingNumber + 1, endingNumber);
    }
}
