/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Update the game score based on game events.
     * This method implements the core scoring logic.
     */
    public void updateScore() {
        // Simple scoring logic - increment score for each game step
        // In a real game, this would be more complex and based on events like kills
        this.score += 10;
    }
    
    /**
     * Get the current score.
     * 
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}