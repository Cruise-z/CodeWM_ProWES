/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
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
     * Updates the score based on game events.
     * This method implements the core scoring logic for the tank game.
     * For example, it could increase score when an enemy is destroyed.
     */
    public void updateScore() {
        // In a more complex implementation, this would calculate score based on
        // various game events like destroying enemies, surviving longer, etc.
        // For this simplified version, we'll just increment the score by a fixed amount
        // each time this method is called.
        this.score += 10;
    }
    
    /**
     * Gets the current score.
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