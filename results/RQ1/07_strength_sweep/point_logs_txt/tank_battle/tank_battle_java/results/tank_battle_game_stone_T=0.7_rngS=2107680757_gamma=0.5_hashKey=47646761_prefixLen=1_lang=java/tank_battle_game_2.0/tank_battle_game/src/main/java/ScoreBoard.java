/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor to initialize the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and game events.
     * In a real implementation, this would include more complex scoring logic
     * such as awarding points for destroying enemies or surviving longer.
     */
    public void updateScore() {
        // Simple scoring logic - increase score by 10 for each collision detected
        // Note: In a real implementation, this would be more sophisticated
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
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}