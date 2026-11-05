/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating and maintaining the score throughout the game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this would handle scoring logic for hits, kills, etc.
     */
    public void updateScore() {
        // Simple scoring logic - increment score for each game cycle
        // In a more complex game, this might be triggered by specific events
        score++;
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