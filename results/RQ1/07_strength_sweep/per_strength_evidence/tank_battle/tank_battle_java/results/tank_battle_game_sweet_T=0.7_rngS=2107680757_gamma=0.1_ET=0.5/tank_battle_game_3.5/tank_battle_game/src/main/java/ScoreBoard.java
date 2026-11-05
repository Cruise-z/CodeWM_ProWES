/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;

    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score.
     * For now, it's a placeholder that can be extended with actual scoring logic.
     */
    public void updateScore() {
        // Placeholder for scoring logic
        // In a real implementation, this might increment score based on kills, time, etc.
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}