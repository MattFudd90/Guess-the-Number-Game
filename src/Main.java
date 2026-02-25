/**
 * Runs the game.
 *
 * Author: Matthew Foord
 * Version: 1.0
 */
public class Main {
    public static void main(String[] args)
    {
        GuessTheNumber game  = new GuessTheNumber();

        //Main game loop, and replay.
        do {
            game.play();
        } while (game.playAgain());

            game.closeScanner();

            System.out.println("Thanks for playing!");
    }
}