/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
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
     * This method is called during the game loop to update the score.
     * In a real implementation, this could be triggered by various events
     * such as tank destruction, bullet hits, etc.
     */
    public void updateScore() {
        // Simple scoring logic - increment score for each game tick
        // In a real game, this would be more complex and based on events
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     * This method can be used to start a new game or reset scores.
     */
    public void resetScore() {
        this.score = 0;
    }
}