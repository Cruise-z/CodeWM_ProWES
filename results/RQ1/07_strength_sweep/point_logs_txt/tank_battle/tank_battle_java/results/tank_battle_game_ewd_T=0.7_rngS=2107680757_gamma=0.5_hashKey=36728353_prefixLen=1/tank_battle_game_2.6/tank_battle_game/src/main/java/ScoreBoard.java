/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    /** The current score of the game */
    private int score;

    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on game events.
     * In a real implementation, this method would be called when events occur
     * such as hitting an enemy tank or destroying a bullet.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a real game, this would be triggered by specific events
        this.score += 10;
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
     * Sets the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}