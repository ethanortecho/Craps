import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();
        String playAgain;

        System.out.println("=== Craps Game ===");

        do {
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;
            int sum = die1 + die2;

            System.out.printf("Rolled: die1=%d, die2=%d, sum=%d%n", die1, die2, sum);

            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Craps! You crapped out (loss).");
            }
            else if (sum == 7 || sum == 11) {
                System.out.println("Natural! You win.");
            }
            else {
                int point = sum;
                System.out.println("Point is " + point + ".");
                boolean rolling = true;

                while (rolling) {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    sum = die1 + die2;

                    System.out.printf("Rolled: die1=%d, die2=%d, sum=%d%n", die1, die2, sum);

                    if (sum == point) {
                        System.out.println("Made point " + point + " — you win!");
                        rolling = false;
                    } else if (sum == 7) {
                        System.out.println("Got a seven — you lose.");
                        rolling = false;
                    } else {
                        System.out.println("Trying for point " + point + "...");
                    }
                }
            }

            System.out.print("Play again (Y/N)? ");
            playAgain = in.nextLine().trim();

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("Goodbye!");
    }
}
