import java.util.Scanner;

public class Activity1 {
    public static void execute(Scanner scanner) {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter birth year: ");
        int birthYear = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        // Calculating age based on birth year (1999 -> Age 27 in 2026)
        int currentYear = 2026;
        int age = currentYear - birthYear;

        System.out.println("----------------------------------------");
        System.out.println("Greetings " + name);
        System.out.println("Your Age is: " + age);
        System.out.println("----------------------------------------");
    }
}