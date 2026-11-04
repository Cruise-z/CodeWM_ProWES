/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule for updating and managing the game score.
 */
public class ScoreBoard {
    // Current score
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
     * Updates the game score based on game events.
     * This method implements the core scoring logic.
     */
    public void updateScore() {
        // In a more complex implementation, this would calculate score
        // based on kills, time survived, etc.
        // For now, we'll just increment the score for demonstration purposes
        this.score++;
    }
    
    /**
     * Gets the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = INITIAL_SCORE;
    }
}