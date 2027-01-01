package miniprojects.bmi_calculator;

import java.util.Scanner;

public class BmiCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your weight in kilograms (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter your height in meters (m): ");
        double height = sc.nextDouble();

        if (weight <= 0 || height <= 0) {
            System.out.println("Weight and height must be positive numbers.");
        } else {
            double bmi = weight / (height * height);
            System.out.printf("Your BMI is: %.2f%n", bmi);

            if (bmi < 18.5) {
                System.out.println("Category: Underweight");
            } else if (bmi < 25.0) {
                System.out.println("Category: Normal weight");
            } else if (bmi < 30.0) {
                System.out.println("Category: Overweight");
            } else {
                System.out.println("Category: Obese");
            }
        }

        sc.close();
    }
}