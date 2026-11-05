/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions and game events.
     * In a real implementation, this would be called after collision detection
     * to adjust the score according to game rules.
     */
    public void updateScore() {
        // In a more complex implementation, this method would:
        // - Increase score when enemies are hit
        // - Decrease score when player is hit
        // - Add bonus points for special events
        // For now, we'll just keep the score as is since no specific scoring rules are defined
        // This method exists to satisfy the interface contract and can be extended later
    }
    
    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the score to a new value.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
    
    /**
     * Adds points to the current score.
     *
     * @param points points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
}