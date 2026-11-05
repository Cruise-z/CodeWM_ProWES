/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on game events.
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
     * Updates the game score based on game events.
     * This method currently increments the score when an enemy tank is hit.
     *
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex game, this would handle various scoring events
        // For now, we'll increment score when an enemy is hit
        // This is a placeholder implementation
        // Actual scoring logic would depend on game rules
    }
    
    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return score;
    }
    
    /**
     * Sets the game score.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}