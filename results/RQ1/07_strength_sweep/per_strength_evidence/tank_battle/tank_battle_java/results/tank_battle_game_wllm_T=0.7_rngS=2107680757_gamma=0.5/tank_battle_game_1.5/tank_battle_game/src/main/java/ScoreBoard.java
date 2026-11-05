/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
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
     * @param game The game instance containing current game state
     */
    public void updateScore(Game game) {
        // For now, we'll just increment score when an enemy is destroyed
        // In a more complex game, this could check for various events
        // and award points accordingly
        
        // Example scoring logic:
        // - Each destroyed enemy gives 100 points
        // - This would typically be implemented by checking 
        //   the state of enemies and comparing with previous state
        
        // Placeholder implementation - in a real game this would
        // check for destroyed enemies and update score accordingly
        // For demonstration purposes, we'll just simulate scoring
        // by checking if any enemies were destroyed in the last frame
        // (This is simplified and would need proper state tracking)
        
        // For now, we'll just increment score by a fixed amount
        // to demonstrate the concept
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score value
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