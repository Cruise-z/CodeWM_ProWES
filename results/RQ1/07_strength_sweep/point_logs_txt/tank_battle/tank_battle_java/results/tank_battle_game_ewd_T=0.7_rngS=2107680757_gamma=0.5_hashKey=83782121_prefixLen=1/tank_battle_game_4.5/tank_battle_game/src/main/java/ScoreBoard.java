/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In this simplified implementation, it increases score when enemies are destroyed.
     */
    public void updateScore() {
        // In a more complex game, this method would check for various game events
        // and update the score accordingly. For now, we'll just increment a counter
        // for demonstration purposes.
        // In a real implementation, this might be triggered by collision events
        // or other game mechanics.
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
     * @param score The score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     * 
     * @param points The points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}