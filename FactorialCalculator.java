import java.util.Scanner; // Import the Scanner class to read user input

public class FactorialCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a Scanner object

        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt(); // Read the integer from the user

        // Check for negative input
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long factorial = 1; // Use long to handle larger factorials
            for (int i = 1; i <= number; i++) {
                factorial *= i; // Multiply factorial by the current number
            }
            System.out.println("The factorial of " + number + " is: " + factorial);
        }

        scanner.close(); // Close the scanner
    }
}