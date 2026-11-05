/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    
    /** The current score of the game */
    private int score;
    
    /**
     * Default constructor for ScoreBoard.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In a simple implementation, this could increase score when enemies are hit.
     */
    public void updateScore() {
        // For now, we'll keep the score logic simple
        // In a more complex game, this might check for killed enemies, destroyed bullets, etc.
        // This method can be extended with more sophisticated scoring rules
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
     * Sets the score to a specific value.
     * 
     * @param score The new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Increases the score by a given amount.
     * 
     * @param points The points to add to the score
     */
    public void addPoints(int points) {
        this.score += points;
    }
}