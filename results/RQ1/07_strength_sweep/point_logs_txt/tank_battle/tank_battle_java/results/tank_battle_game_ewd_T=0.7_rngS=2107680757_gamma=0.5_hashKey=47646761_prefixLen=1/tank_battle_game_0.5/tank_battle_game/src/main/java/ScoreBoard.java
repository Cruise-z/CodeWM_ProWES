/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring rules for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * This method currently increments the score when called,
     * but can be extended to handle different scoring scenarios.
     */
    public void updateScore() {
        // Simple increment for demonstration purposes
        // In a real implementation, this could be based on kills, time, etc.
        this.score++;
    }
    
    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the game score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}