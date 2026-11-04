/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score.
     * This method contains the logic for updating the score based on game events.
     * For example, when a bullet hits an enemy tank, the score increases.
     */
    public void updateScore() {
        // In a more complex implementation, this would contain logic to update score
        // based on game events like destroying enemies, etc.
        // For now, we'll just increment the score by a fixed amount for demonstration
        this.score += 10;
    }
    
    /**
     * Gets the current game score.
     * 
     * @return The current score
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