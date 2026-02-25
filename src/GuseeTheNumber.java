import java.util.Random;
import java.util.Scanner;

/**
 * A number guessing game played on the consol.
 *
 * The user chooses a difficulty which determines the range of numbers in which the user will have to guess.
 * The user has a limited amount of attempts to correctly guess the random target number.
 *
 * Author: Matthew Foord
 * Version: 1.0
 */
class GuessTheNumber {

    private Random rand;
    private Scanner input;

    private static final int MAX_GUESSES = 10;

    private int maxNumber;
    private int minNumber;
    private int targetNumber;
    private int attempts;
    private int guess;
    private boolean correct;

    private ResponseGenerator responseGenerator;

    /**
     * Constructor to create a new GuessTheNumber instance.
     * Creates the required objects needed for the game.
     */
    public GuessTheNumber() {
        rand = new Random();
        input = new Scanner(System.in);
        responseGenerator = new ResponseGenerator();
    }

    /**
     * Prompts the user to choose a difficulty.
     *
     * @return the maximum number range depending on chosen difficulty.
     */
    public int chooseDifficulty() {
        int choice = 0;

        while (choice < 1 || choice > 3) {
            System.out.println("Choose a difficulty:");
            System.out.println("1 - Wimp (1 - 25)");
            System.out.println("2 - Rookie (2 - 50)");
            System.out.println("3 - Pro (3 - 100)");
            System.out.print("-> ");

            //Checks for valid input.
            while (!input.hasNextInt()) {
                System.out.print("Invalid input dummy! Enter 1, 2, or 3: ");
                input.next();
            }

            choice = input.nextInt();
        }

        //Returns the maximum number range based on the users choice.
        if (choice == 1) {
            return 25;
        } else if (choice == 2) {
            return 50;
        } else {
            return 100;
        }
    }

    /**
     * Resets the game state for a new game.
     */
    public void resetGameState()
    {
        maxNumber = chooseDifficulty();
        minNumber = 1;
        targetNumber = rand.nextInt(maxNumber) + 1;
        attempts = 0;
        correct = false;
    }

    /**
     * Displays the game introduction and the rules.
     */
    public void printIntro() {
        System.out.println("\nGuess the number game!");
        System.out.println("You only got 10 chances to pick wisely.");
        System.out.println("Enter a number between " + minNumber + " and " + maxNumber + ".");
    }

    /**
     * Prompts the user for a guess.
     *
     * @return guess - the guess input by the user.
     */
    public int getGuess() {
        //Provides the user feedback based on their number of attempts.
        if (attempts == 0) {
            System.out.println(" ");
            System.out.print("Guess a number: ");
        } else if (attempts <= 5) {
            System.out.println("Attempt number (" + attempts + ")");
            System.out.println(" ");
            System.out.print("Guess a number: ");
        } else {
            int attemptsRemaining = MAX_GUESSES - attempts;
            System.out.println("Only " + attemptsRemaining + " attempts remaining!");
            System.out.println(" ");
            System.out.print("Guess a number: ");
        }

        //Checks for valid input.
        while (!input.hasNextInt()) {
            System.out.print("Invalid input dummy! Enter a number: ");
            input.next();
        }

        guess = input.nextInt();
        return guess;
    }

    /**
     * Determine whether the users guess is correct.
     *
     * @param guess - the users guessed number.
     * @return false is users guess is incorrect, otherwise return true.
     */
    public boolean processGuess(int guess) {
        //check if the users guess is within range.
        if (guess < minNumber || guess > maxNumber) {
            System.out.println("Out of range moron! Stay between " + minNumber + " and " + maxNumber + ".");
            return false;
        }

        //Gives feedback to the user.
        if (guess < targetNumber) {
            System.out.println(responseGenerator.getTooLowResponse());
            return false;
        } else if (guess > targetNumber) {
            System.out.println(responseGenerator.getTooHighResponse());
            return false;
        }
        //Correct guess.
        return true;
    }

    /**
     * Displays the result based on the users' performance.
     */
    public void printResult() {
        if (attempts == 1) {
            System.out.println("Got it in one!");
        } else if (attempts > 5) {
            System.out.println("It took you " + attempts + " attempts.");
        } else {
            System.out.println("Congrats it only took " + attempts + " attempts, nice going!");
        }
    }

    /**
     * Prompts the user to decide whether they want to play again.
     *
     * @return true if the user wants to play again, otherwise false if they do not.
     */
    public boolean playAgain()
    {
        if (correct) {
            System.out.println("\nBet you can't get it right again! PLay again? (y/n)");
        } else {
            System.out.println("\nAww unlucky! PLay again? (y/n)");
        }
        String answer = input.next().trim().toLowerCase();
        return answer.equals("y");
    }

    // Executes the game loop.
    public void play() {
        resetGameState();
        printIntro();

        //Main game loop.
        while (!correct && attempts < MAX_GUESSES) {
            getGuess();
            attempts++;
            correct = processGuess(guess);
        }

        // Display outcome of the game.
        if (!correct) {
            System.out.println("Out of guesses. The number was " + targetNumber + ".");
        } else {
            printResult();
        }
    }

    /**
     * Closes the scanner.
     */
    public void closeScanner()
    {
        input.close();
    }
}
