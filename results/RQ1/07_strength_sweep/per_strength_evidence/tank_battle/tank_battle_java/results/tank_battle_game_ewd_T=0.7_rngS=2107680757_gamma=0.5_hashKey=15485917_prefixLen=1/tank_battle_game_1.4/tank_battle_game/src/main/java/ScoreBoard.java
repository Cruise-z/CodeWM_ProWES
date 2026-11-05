/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring rules for the tank game.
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
     * Updates the game score based on game events.
     * This method is called during the game loop to update the score
     * when enemies are destroyed or other scoring events occur.
     *
     * @param game the current game instance containing all entities
     */
    public void updateScore(Game game) {
        // In a more complex game, this might check for destroyed enemies
        // and update score accordingly. For now, we'll just increment
        // the score for demonstration purposes.
        this.score += 1;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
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