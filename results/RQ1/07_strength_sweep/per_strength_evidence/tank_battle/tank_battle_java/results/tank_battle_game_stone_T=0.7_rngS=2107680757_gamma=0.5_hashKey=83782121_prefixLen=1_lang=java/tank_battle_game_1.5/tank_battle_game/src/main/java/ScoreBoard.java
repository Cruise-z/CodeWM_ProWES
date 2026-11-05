/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Current score of the game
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
     * This method implements the scoring logic for the game.
     * For example, when an enemy tank is destroyed, the player earns points.
     */
    public void updateScore() {
        // In a more complex game, this method might:
        // - Check for destroyed enemies
        // - Update score based on enemy type
        // - Handle player actions
        
        // For this simplified implementation, we'll just increment the score
        // when called (simulating some game event)
        this.score += 10;
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return the current score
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