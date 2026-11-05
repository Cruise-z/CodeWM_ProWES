/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Update the game score based on game events.
     * In a simplified implementation, this increases score when enemies are destroyed.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Check for destroyed enemies
        // - Increase score accordingly
        // - Handle other scoring events
        
        // For now, we'll just increment the score by a small amount
        // to demonstrate the concept
        this.score += 1;
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}