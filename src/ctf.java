import java.util.Scanner;

class CelsiusToFahrenheit {
    public static void main(String[] args) {
        // Create a scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();

        // Convert Celsius to Fahrenheit using the formula
        double fahrenheit = (celsius * 9/5) + 32;

        // Display the result
        System.out.println(celsius + " Celsius is equal to " + fahrenheit + " Fahrenheit.");

        // Close the scanner object
        scanner.close();
    }
}
