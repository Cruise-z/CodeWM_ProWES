/**
 * ScoreBoard class keeps track of the game score.
 * It provides methods to update and retrieve the current score.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In this implementation, it simply increments the score by a fixed amount.
     */
    public void updateScore() {
        // For simplicity, we're not implementing complex scoring logic here
        // In a more detailed implementation, this could handle different types of events
        // and apply appropriate scoring rules
        this.score += 10; // Default increment for general game events
    }

    /**
     * Updates the score by a specific amount.
     *
     * @param points The number of points to add to the score
     */
    public void updateScore(int points) {
        this.score += points;
    }

    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}