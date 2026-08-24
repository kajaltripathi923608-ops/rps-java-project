import java.util.Scanner;
import java.util.Random;

public class Demo {
    public static void main(String[] args) {
        // 0 for Rock
        // 1 for Paper
        // 2 for Scissors
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your choice (0 for Rock, 1 for Paper, 2 for Scissors): ");
        int userChoice = scanner.nextInt();
        Random random = new Random();
        int computerChoice = random.nextInt(3);
        if (userChoice == computerChoice) {
            System.out.println("It's a tie!");
        } else if ((userChoice == 0 && computerChoice == 2) ||
                   (userChoice == 1 && computerChoice == 0) ||
                   (userChoice == 2 && computerChoice == 1)) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
    }
}