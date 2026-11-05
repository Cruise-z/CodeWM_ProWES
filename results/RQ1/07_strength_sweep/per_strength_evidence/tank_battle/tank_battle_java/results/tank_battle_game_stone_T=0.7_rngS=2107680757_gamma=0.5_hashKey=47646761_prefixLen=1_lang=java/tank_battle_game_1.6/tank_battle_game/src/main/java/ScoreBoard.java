/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the game score.
 */
public class ScoreBoard {
    
    // Current score of the game
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this might be called when tanks are destroyed or other events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score by a small amount
        // In a more complex game, this would be based on actual game events
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score value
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