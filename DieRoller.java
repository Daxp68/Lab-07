// DieRoller.java
import java.util.Random;
import java.util.Scanner;

public class DieRoller {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner in = new Scanner(System.in);
        String choice;

        do {
            System.out.printf("%-5s %-4s %-4s %-4s %-4s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("-------------------------------------------------");

            int rollCount = 0;
            while (true) {
                rollCount++;
                int d1 = rand.nextInt(6) + 1; // 1-6
                int d2 = rand.nextInt(6) + 1;
                int d3 = rand.nextInt(6) + 1;
                int sum = d1 + d2 + d3;

                System.out.printf("%-5d %-4d %-4d %-4d %-4d%n", rollCount, d1, d2, d3, sum);

                // check for triple
                if (d1 == d2 && d2 == d3) {
                    System.out.println("\nTriple rolled! (All dice: " + d1 + ")");
                    break;
                }
            }

            System.out.print("\nRoll again? (y to continue, any other key to quit): ");
            choice = in.nextLine().trim().toLowerCase();
            System.out.println();
        } while (choice.equals("y"));

        System.out.println("Thanks for using DieRoller. Goodbye!");
        in.close();
    }
}
