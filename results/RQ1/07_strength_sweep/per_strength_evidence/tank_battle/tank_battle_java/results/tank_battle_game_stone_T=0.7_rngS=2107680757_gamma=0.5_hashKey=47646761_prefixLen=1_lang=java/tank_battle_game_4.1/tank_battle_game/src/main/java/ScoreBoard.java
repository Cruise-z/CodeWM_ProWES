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
     * In this basic implementation, score increases when enemies are hit.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Increase score when enemies are destroyed
        // - Decrease score for player damage
        // - Handle other scoring events
        
        // For now, we'll keep the score simple and just increment it
        // This is a placeholder for more complex scoring logic
        this.score += 10;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}