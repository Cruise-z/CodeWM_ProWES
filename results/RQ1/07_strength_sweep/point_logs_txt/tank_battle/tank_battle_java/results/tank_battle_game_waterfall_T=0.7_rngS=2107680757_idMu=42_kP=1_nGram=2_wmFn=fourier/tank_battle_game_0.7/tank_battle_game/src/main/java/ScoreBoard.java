/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    
    // Current game score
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
     * In a more complex implementation, this would handle different scoring rules.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a real implementation, this might be called when enemies are destroyed
        // or other game events occur
        score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return current score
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