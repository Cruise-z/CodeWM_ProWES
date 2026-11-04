/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating and managing game scores.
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
     * Updates the game score based on game events.
     * In this simple implementation, score increases when enemies are hit.
     * This method can be extended to handle different scoring rules.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex game, this could check for killed enemies, destroyed objects, etc.
        // For now, we'll just increment score for demonstration purposes
        // This is a stub implementation - actual scoring logic would depend on game rules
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
     * Used for resetting or directly setting score in certain game states.
     *
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Increases the score by a specified amount.
     * Useful for adding points for kills, objectives, etc.
     *
     * @param points the points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}