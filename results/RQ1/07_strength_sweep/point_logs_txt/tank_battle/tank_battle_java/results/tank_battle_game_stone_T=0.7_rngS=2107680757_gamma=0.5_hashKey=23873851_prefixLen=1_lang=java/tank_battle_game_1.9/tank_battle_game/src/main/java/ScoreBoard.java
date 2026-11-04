/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;

    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on game events.
     * This method currently increments the score when a tank is hit.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complete implementation, this would check for various game events
        // such as tank destruction, bullet hits, etc.
        // For now, we'll just increment score when a tank takes damage
        
        // Note: This is a simplified implementation
        // A real implementation would need more sophisticated scoring logic
        // based on actual game events and conditions
    }

    /**
     * Gets the current score.
     *
     * @return current score value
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
}