/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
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
     * This method is called during the game loop to update the score.
     */
    public void updateScore() {
        // In a more complex implementation, this method might:
        // - Add points for destroying enemies
        // - Subtract points for taking damage
        // - Add bonus points for special achievements
        
        // For now, we'll just increment the score by a fixed amount
        // to demonstrate the concept
        this.score += 10;
    }
    
    /**
     * Get the current score.
     * 
     * @return current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}