/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In this simplified implementation, it just increases the score by a fixed amount.
     */
    public void updateScore() {
        // In a more complex implementation, this would handle various scoring scenarios
        // For now, we just increment the score
        this.score += 1;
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
        return score;
    }
}