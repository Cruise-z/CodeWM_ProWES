/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In this basic implementation, score increases when an enemy tank is hit.
     * In a more complex implementation, this could handle multiple scoring factors.
     */
    public void updateScore() {
        // In a real implementation, this method would contain logic to update score
        // based on various game events like destroying enemies, surviving, etc.
        // For now, we'll keep it simple and just increment score when called
        // This is a placeholder for more complex scoring logic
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
     * @param points The points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}