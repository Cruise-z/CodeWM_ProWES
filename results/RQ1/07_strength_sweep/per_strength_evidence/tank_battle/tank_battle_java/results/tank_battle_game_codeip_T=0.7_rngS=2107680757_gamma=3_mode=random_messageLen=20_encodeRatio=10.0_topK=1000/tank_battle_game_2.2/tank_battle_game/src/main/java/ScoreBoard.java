/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores during gameplay.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on current events.
     * In a real implementation, this would check for kills or other scoring events.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a real game, this would be triggered by specific events like enemy kills
        this.score += 10;
    }

    /**
     * Gets the current score.
     *
     * @return current score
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