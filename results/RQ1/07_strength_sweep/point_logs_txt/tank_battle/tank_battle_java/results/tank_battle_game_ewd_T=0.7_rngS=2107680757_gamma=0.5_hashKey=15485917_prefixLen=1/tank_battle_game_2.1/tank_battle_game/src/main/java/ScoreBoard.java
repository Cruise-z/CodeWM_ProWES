/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating scores based on game events.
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
     * Updates the score based on game events.
     * This method is called during game updates to adjust the score.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex implementation, this would calculate score based on:
        // - Enemy kills
        // - Time survived
        // - Accuracy
        
        // For now, we'll just increment the score for demonstration purposes
        this.score += 1;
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