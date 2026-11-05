/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores
 * based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current score
    private int score;

    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on game events.
     * In a simple implementation, this could be called when tanks are destroyed.
     * For now, it's a placeholder that can be extended with actual scoring logic.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic to update score
        // based on various events like destroying enemies, collecting power-ups, etc.
        // For this basic implementation, we'll keep it simple.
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