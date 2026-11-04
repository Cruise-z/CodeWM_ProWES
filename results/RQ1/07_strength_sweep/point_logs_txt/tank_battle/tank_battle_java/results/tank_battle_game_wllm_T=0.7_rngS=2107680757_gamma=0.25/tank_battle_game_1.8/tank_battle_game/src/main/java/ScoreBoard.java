/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Default initial score
    private static final int INITIAL_SCORE = 0;
    
    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }
    
    /**
     * Update the game score based on game events.
     * This method implements the core scoring logic.
     */
    public void updateScore() {
        // In a more complex implementation, this would contain logic
        // to update score based on kills, time, etc.
        // For now, we'll just increment the score for demonstration purposes
        this.score++;
    }
    
    /**
     * Get the current score.
     * 
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}