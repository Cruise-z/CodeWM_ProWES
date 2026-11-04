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
     * In a more complete implementation, this would handle various scoring scenarios.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a real implementation, this method would check for various game events
        // such as tank destruction, bullet hits, etc., and update the score accordingly
        
        // For now, we'll just increment the score slightly to demonstrate the concept
        // This is a placeholder implementation - in a full game, you'd have more complex logic
        this.score += 1;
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}