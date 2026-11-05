/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would handle scoring logic for various events.
     */
    public void updateScore() {
        // In a real implementation, this method would contain logic to update
        // the score based on game events like destroying enemies, etc.
        // For now, we'll just increment the score for demonstration purposes.
        score += 10;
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
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}