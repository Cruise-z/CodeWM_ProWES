/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores in the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Update the score based on game events.
     * This method implements the scoring logic for the tank game.
     * For example, when a tank is hit, the score might increase.
     */
    public void updateScore() {
        // In a more complex implementation, this could check for various game events
        // and update the score accordingly
        // For now, we'll just increment the score for demonstration purposes
        this.score += 1;
    }

    /**
     * Get the current score.
     *
     * @return current score value
     */
    public int getScore() {
        return score;
    }

    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}