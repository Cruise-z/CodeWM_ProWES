/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    
    /** The current score of the game */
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
     * In a real implementation, this might increase score when enemies are destroyed
     * or decrease when player tank is hit.
     */
    public void updateScore() {
        // For now, we'll just increment the score by 10 for demonstration purposes
        // In a real implementation, this would be based on actual game events
        this.score += 10;
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}