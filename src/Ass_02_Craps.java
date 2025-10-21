import java.util.Random;
import java.util.Scanner;

public class Ass_02_Craps {

    // Helper to roll two dice and return their sum in an int[3]: {die1, die2, sum}
    private static int[] rollTwoDice(Random rnd) {
        int d1 = rnd.nextInt(6) + 1;
        int d2 = rnd.nextInt(6) + 1;
        int sum = d1 + d2;
        return new int[]{d1, d2, sum};
    }

    // Print a single roll result nicely
    private static void printRoll(int d1, int d2, int sum) {
        System.out.printf("Rolled: die1=%d, die2=%d  => sum=%d%n", d1, d2, sum);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("=== Craps Game Simulation (Ass_02_Craps) ===");
        boolean playAgain = true;

        while (playAgain) {
            System.out.println("\nNew game starting...");
            // initial roll
            int[] first = rollTwoDice(rnd);
            int d1 = first[0], d2 = first[1], sum = first[2];
            printRoll(d1, d2, sum);

            // Outcomes for initial roll
            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Result: Craps! (crapped out) — you lose.");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Result: Natural! — you win.");
            } else {
                // sum becomes the point
                int point = sum;
                System.out.printf("Result: Point is set to %d. Now rolling until you make the point or roll a 7.%n", point);

                boolean roundOver = false;
                while (!roundOver) {
                    int[] next = rollTwoDice(rnd);
                    int nd1 = next[0], nd2 = next[1], nsum = next[2];
                    printRoll(nd1, nd2, nsum);

                    if (nsum == point) {
                        System.out.println("Status: Made point and won!");
                        roundOver = true;
                    } else if (nsum == 7) {
                        System.out.println("Status: Rolled a 7 — you lose.");
                        roundOver = true;
                    } else {
                        System.out.println("Status: Trying for point...");
                    }
                }
            }

            // Prompt to play again (accept y/yes or n/no)
            System.out.print("\nPlay again? (y/n): ");
            String reply = in.next().trim().toLowerCase();
            if (!(reply.equals("y") || reply.equals("yes"))) {
                playAgain = false;
                System.out.println("Thanks for playing — exiting.");
            }
        }

        in.close();
    }
}
