package miniprojects.age_calculator;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your date of birth (YYYY-MM-DD): ");
            String input = scanner.nextLine().trim();

            LocalDate birthDate = LocalDate.parse(input);
            LocalDate today = LocalDate.now();

            if (birthDate.isAfter(today)) {
                System.out.println("Birth date cannot be in the future.");
                return;
            }

            Period age = Period.between(birthDate, today);
            System.out.printf("You are %d years, %d months, and %d days old.%n",
                    age.getYears(), age.getMonths(), age.getDays());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid format. Please use YYYY-MM-DD (e.g., 2002-05-14).");
        }
    }
}