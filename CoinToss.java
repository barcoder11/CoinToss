import java.util.Random;
import java.util.Scanner;

/**
 *  The Program gets user input then stimulates fipping a coin and after reports if the guess was correct.
 * @author Sangay Pemba
 * @since 10/4/25
 */

public class CoinToss {
    public static void main(String[] args) {
        theGuess();
        
    //Input
    }
    public static void theGuess() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter a seed:");
    int seed = scanner.nextInt();
    
    Random rand = new Random(seed);

    System.out.println("What is your guess (1 for heads or 2 for tails)?");
    int guess = scanner.nextInt();

    System.out.println("Flipping the coin.");
    
    int result = rand.nextInt(10);

    //Output
    if (result < 5 ) {
    System.out.println("Heads!");
     if (guess == 1) {
        System.out.println("You guessed right!");
    } else {
        System.out.println("Sorry, try again!");
    }

    } else {
        System.out.println("Tails!");
        if (guess == 2) {
            System.out.println("You guessed right!");
        } else  {
            System.out.println("Sorry, try again!");
        }
    }
    }
}
