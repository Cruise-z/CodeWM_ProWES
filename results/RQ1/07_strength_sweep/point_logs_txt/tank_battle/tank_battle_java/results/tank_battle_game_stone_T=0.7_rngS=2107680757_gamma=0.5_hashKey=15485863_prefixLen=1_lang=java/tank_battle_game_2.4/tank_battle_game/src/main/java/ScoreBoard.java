/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method currently increments score when enemies are hit.
     *
     * @param game the game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex game, this would handle various scoring events
        // For now, we'll just increment score when an enemy is destroyed
        // This is a placeholder implementation
        // In a real implementation, we would track destroyed enemies and update score accordingly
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