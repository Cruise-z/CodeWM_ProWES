/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating and maintaining the score throughout the game.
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
     * In a real implementation, this might be called when tanks are destroyed
     * or other scoring events occur.
     */
    public void updateScore() {
        // For now, we'll just increment the score for demonstration purposes
        // In a real game, this would be triggered by specific events
        score += 10;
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