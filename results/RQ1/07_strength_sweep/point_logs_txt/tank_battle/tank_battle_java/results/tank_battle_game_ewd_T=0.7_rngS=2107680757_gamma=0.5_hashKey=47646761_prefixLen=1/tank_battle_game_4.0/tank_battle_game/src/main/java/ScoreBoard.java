/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores in the tank game.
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
     * In a real implementation, this would be called after detecting collisions
     * and updating game state.
     */
    public void updateScore() {
        // In a simple implementation, we could increase score for each collision detected
        // For now, we'll just increment the score by a fixed amount for demonstration
        this.score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}