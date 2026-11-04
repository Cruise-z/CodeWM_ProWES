/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores in the tank game.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /**
     * Default constructor for ScoreBoard.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a simple implementation, this could increase score when enemies are hit.
     * For now, it's a placeholder that can be extended with actual scoring logic.
     */
    public void updateScore() {
        // Placeholder for score update logic
        // In a more complex implementation, this might:
        // - Increase score when an enemy tank is destroyed
        // - Decrease score when player tank is hit
        // - Add bonus points for special actions
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a specific value.
     * 
     * @param score The new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Increases the score by a specified amount.
     * 
     * @param amount The amount to increase the score by
     */
    public void increaseScore(int amount) {
        this.score += amount;
    }
}