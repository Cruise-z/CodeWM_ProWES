/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method implements the scoring logic for the tank game.
     * For example, when an enemy is destroyed, the player earns points.
     */
    public void updateScore() {
        // Placeholder implementation - in a real game this would be more complex
        // For now, we'll just increment score for demonstration purposes
        // In a full implementation, this would check for destroyed enemies, etc.
        this.score += 10; // Example: 10 points for each update
    }
    
    /**
     * Gets the current game score.
     * 
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the game score.
     * 
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}