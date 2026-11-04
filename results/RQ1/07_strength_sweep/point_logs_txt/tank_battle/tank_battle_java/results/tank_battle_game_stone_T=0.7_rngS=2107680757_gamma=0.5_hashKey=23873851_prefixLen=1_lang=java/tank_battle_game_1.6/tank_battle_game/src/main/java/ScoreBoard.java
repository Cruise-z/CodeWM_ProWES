/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;

    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on game events.
     * In a more complex implementation, this would handle different types of scoring events.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex game, this method would check for various scoring events
        // For now, we'll just increment the score for each bullet fired
        // This is a placeholder implementation
        
        // Example scoring logic:
        // - 10 points for each enemy tank hit
        // - 5 points for each bullet fired
        // - 20 points for each enemy destroyed
        
        // For now, we'll simply increment the score by a fixed amount
        // This is a simplified implementation
        this.score += 1;
    }

    /**
     * Gets the current score of the game.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score of the game.
     *
     * @param score new score value
     */
    public void setScore(int score) {
        this.score = score;
    }
}