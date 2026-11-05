/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score
     * when certain events occur (like destroying an enemy).
     * 
     * @param game The game instance containing current state
     */
    public void updateScore(Game game) {
        // In a more complex game, this could check for various events
        // For now, we'll just increment score for each enemy destroyed
        // This is a placeholder implementation
        
        // Example scoring logic:
        // - Each enemy destroyed gives 100 points
        // - Player hit deducts 50 points
        // - Bonus points for special actions
        
        // For simplicity in this basic implementation, we'll just increment
        // the score by a fixed amount for demonstration purposes
        // In a real implementation, this would check game state for events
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