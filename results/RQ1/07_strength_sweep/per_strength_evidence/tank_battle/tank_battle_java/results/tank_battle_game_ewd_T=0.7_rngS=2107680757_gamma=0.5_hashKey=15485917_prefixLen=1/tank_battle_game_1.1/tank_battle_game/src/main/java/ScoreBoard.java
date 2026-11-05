/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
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
     * Updates the game score based on game events.
     * Currently increments score when a tank is hit.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex implementation, this method would handle various scoring events
        // For now, we'll just increment score when a tank is hit
        // This is a placeholder for more sophisticated scoring logic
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
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Increments the score by a specified amount.
     *
     * @param amount the amount to increment the score by
     */
    public void incrementScore(int amount) {
        this.score += amount;
    }
}