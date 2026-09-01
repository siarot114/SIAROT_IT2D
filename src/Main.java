import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("----------------------------------------");
        System.out.println("-----PORTFOLIO OF ACTIVITY-----");
        System.out.println("NAME: MIKE GWAPO");
        System.out.println("SECTION AND YEAR: IT2G");
        System.out.println("----------------CONTENTS----------------");
        System.out.println("1. Activity 1");
        System.out.println("----------------------------------------");
        System.out.print("Enter Selection: ");

        int selection = scanner.nextInt();
        scanner.nextLine(); // Clear buffer

        System.out.println("----------------------------------------");

        if (selection == 1) {
            Activity1.execute(scanner);
        } else {
            System.out.println("Invalid selection.");
        }

        scanner.close();
    }
}