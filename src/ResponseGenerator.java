import java.util.Random;

/**
 * Generates repsonses to the user  incorrect guesses.
 * Prevents the same responses from being repeated.
 *
 * AUthor: Matthew Foord
 * Version: 1.0
 */
public class ResponseGenerator {

    private final Random rand;
    private String lastUsedLowResponse = "";
    private String lastUsedHighResponse = "";

    //Responses when the users guess is too low.
    private final String[] tooLowResponses = {
            "Too Low.",
            "Nope, higher bro.",
            "Aim up a little.",
            "Need to go higher.",
            "Go higher.",
            "C'mon, you're thinking too small.",
            "Try a little higher.",
            "Again, but higher.",
            "Maybe try a little higher.",
            "Go higher.",
            "Go big, or go home."
    };

    //Responses for when the users guess is too high.
    private final String[] tooHighResponses = {
            "Too High.",
            "Nope, lower bro.",
            "Aim down a little.",
            "Need to go lower.",
            "Go lower.",
            "Think smaller!",
            "Maybe try smaller.",
            "Just a little lower.",
            "Almost, just a bit too high.",
            "I would go lower if i was you."
    };

    /**
     * Constructor to create a ResponseGenerator instance.
     * Initialises a Random object.
     */
    public ResponseGenerator()
    {
        rand = new Random();
    }

    /**
     * Returns a random too low response.
     * Ensures the same response is not repeated.
     *
     * @return currentResponse - a too low response.
     */
    public String getTooLowResponse() {
        String currentResponse = tooLowResponses[rand.nextInt(tooLowResponses.length)];

        //Prevents the same response is repeating immediately after another.
        while (currentResponse.equals(lastUsedLowResponse)) {
            currentResponse = tooLowResponses[rand.nextInt(tooLowResponses.length)];
        }

        lastUsedLowResponse = currentResponse;

        return currentResponse;
    }

    /**
     * Returns a random too high response.
     * Ensures the same response is not repeated.
     *
     * @return currentResponse - a too high response.
     */
    public String getTooHighResponse() {
        String currentResponse = tooHighResponses[rand.nextInt(tooHighResponses.length)];

        //Prevents the same response form repeating immediately after another.
        while (currentResponse.equals(lastUsedHighResponse)) {
            currentResponse = tooHighResponses[rand.nextInt(tooHighResponses.length)];
        }

        lastUsedHighResponse = currentResponse;

        return currentResponse;
    }
}
