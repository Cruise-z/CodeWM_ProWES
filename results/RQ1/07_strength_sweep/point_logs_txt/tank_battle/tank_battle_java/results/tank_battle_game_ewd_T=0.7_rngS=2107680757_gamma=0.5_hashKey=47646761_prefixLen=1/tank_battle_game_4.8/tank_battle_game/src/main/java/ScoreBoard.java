/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    
    // Current game score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and events.
     * In a real implementation, this would take into account various game events
     * such as enemy destruction, player damage, etc.
     */
    public void updateScore() {
        // In a simple implementation, we could increase score for each enemy destroyed
        // For now, we'll just increment a counter to show the concept
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return current score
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