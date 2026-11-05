/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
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
     * Updates the score based on game events.
     * This method currently increments the score by 100 for each enemy destroyed.
     * In a more complex game, this could be extended to handle different scoring rules.
     */
    public void updateScore() {
        // In a real implementation, this would be called with appropriate parameters
        // For now, we'll just increment the score as an example
        // This is a placeholder implementation
        this.score += 100;
    }

    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}