/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    
    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * In this simplified implementation, it increases the score when a tank is hit.
     */
    public void updateScore() {
        // In a more complex game, this would contain logic for different scoring events
        // For now, we'll just increment the score for demonstration purposes
        this.score += 10;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return score;
    }
}