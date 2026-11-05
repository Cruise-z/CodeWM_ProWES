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
     * This method is called during the game loop to update the score.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complete implementation, this would check for various game events
        // such as tank destruction, bullet hits, etc.
        // For now, we'll just increment score for demonstration purposes
        
        // Example scoring logic:
        // - Each enemy tank destroyed: +100 points
        // - Each bullet hit: +10 points
        // - Player survival bonus: +1 point per second
        
        // This is a placeholder implementation
        // In a real game, this would contain actual scoring logic based on game state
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}