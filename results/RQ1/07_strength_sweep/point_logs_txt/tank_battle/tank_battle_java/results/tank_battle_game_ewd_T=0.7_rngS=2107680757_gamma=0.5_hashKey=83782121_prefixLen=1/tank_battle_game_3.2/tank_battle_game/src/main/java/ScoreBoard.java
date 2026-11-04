/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule logic for updating and managing the score.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    /**
     * Default constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This method implements the scoring logic for the game.
     */
    public void updateScore() {
        // In a more complex game, this could include:
        // - Points for destroying enemies
        // - Time bonuses
        // - Multipliers
        // For now, we'll keep it simple and just increment a base score
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
}