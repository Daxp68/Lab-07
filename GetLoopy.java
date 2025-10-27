// GetLoopy.java
// Part A: Tasks 1-4 (for loops; use System.out.print)
// Part B: Tasks 5-7 (nested for loops)

public class GetLoopy {
    public static void main(String[] args) {
        System.out.println("Part A: Tasks 1-4 (Counting for loops)\n");

        // Task 1: count up by 1 from 0 to 30
        System.out.print("Task 1 (0 to 30): ");
        for (int i = 0; i <= 30; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // Task 2: count down by 1 from 30 to 0
        System.out.print("Task 2 (30 to 0): ");
        for (int i = 30; i >= 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // Task 3: count up by 3 from 0 to 18
        System.out.print("Task 3 (0 to 18 by 3): ");
        for (int i = 0; i <= 18; i += 3) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // Task 4: count down by 2 from 10 to 0
        System.out.print("Task 4 (10 to 0 by -2): ");
        for (int i = 10; i >= 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println("\n\nPart B: Tasks 5-7 (Nested for loops)\n");

        // Task 5:
        System.out.println("Task 5:");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
                if (col < row) System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println();

        // Task 6:
        System.out.println("Task 6:");
        for (int row = 5; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
                if (col < row) System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println();

        // Task 7:
        System.out.println("Task 7:");
        for (int r = 1; r <= 5; r++) {
            for (int c = 1; c <= 5; c++) {
                System.out.print("*");
                if (c < 5) System.out.print(" ");
            }
            System.out.println();
        }
    }
}
