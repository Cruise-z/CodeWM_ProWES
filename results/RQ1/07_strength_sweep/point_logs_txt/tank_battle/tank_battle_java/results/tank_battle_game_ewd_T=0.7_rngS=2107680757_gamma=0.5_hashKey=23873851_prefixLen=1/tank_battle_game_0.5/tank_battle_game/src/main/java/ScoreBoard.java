/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating and managing game scores.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method implements the scoring rules for the game.
     * For example, when an enemy tank is hit, the player earns points.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic
        // to calculate and update the score based on various events
        // For now, we'll just increment the score for demonstration
        // In a real implementation, this might be triggered by collision events
        // or other game actions
        score += 10; // Example scoring rule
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
        score = 0;
    }
}