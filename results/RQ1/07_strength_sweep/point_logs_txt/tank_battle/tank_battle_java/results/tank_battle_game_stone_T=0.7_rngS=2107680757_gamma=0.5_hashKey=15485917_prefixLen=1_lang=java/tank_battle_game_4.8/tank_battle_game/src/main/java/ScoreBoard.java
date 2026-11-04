/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to the default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Update the game score based on game events.
     * This method implements the core scoring logic.
     * For example, award points for destroying enemies or surviving.
     */
    public void updateScore() {
        // In a more complete implementation, this would calculate and update the score
        // based on game events like enemy destruction, player survival, etc.
        // For this simplified version, we'll just increment the score by a fixed amount
        // as an example of how the scoring system works.
        this.score += 10;
    }
    
    /**
     * Get the current score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}