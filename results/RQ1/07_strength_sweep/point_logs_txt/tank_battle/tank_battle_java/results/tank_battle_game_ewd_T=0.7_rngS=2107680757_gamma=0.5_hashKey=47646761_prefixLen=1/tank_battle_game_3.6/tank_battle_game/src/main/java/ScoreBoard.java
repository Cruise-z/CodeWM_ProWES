/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    
    // Current score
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
     * In a simplified implementation, this increases score when enemies are hit.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic to update score
        // based on various events like destroying enemies, collecting power-ups, etc.
        // For now, we'll just increment the score by a fixed amount for demonstration.
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }
}