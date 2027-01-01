package miniprojects.temperature_converter;

import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Choose an option (1 or 2): ");
        int choice = scanner.nextInt();

        System.out.print("Enter temperature: ");
        double temp = scanner.nextDouble();

        if (choice == 1) {
            double fahrenheit = (temp * 9.0 / 5.0) + 32;
            System.out.printf("%.2f °C = %.2f °F%n", temp, fahrenheit);
        } else if (choice == 2) {
            double celsius = (temp - 32) * 5.0 / 9.0;
            System.out.printf("%.2f °F = %.2f °C%n", temp, celsius);
        } else {
            System.out.println("Invalid option.");
        }

        scanner.close();
    }
}
