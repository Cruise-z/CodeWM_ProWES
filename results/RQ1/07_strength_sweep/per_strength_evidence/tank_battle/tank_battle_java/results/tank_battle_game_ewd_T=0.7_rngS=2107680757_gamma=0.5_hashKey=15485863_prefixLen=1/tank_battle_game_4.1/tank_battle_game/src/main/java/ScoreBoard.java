/**
 * ScoreBoard class keeps track of the game score.
 * It implements the pure rule for updating scores based on game events.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Score increment for different events
    private static final int SCORE_PER_ENEMY_DESTROYED = 100;
    private static final int SCORE_PER_BULLET_HIT = 50;
    
    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * For simplicity, this implementation just increments the score by a fixed amount.
     * In a real game, this would be more sophisticated and consider various factors.
     */
    public void updateScore() {
        // In a real implementation, this would be called with appropriate parameters
        // to determine how much to increment the score based on game events
        // For now, we'll simulate a simple score increase
        this.score += SCORE_PER_ENEMY_DESTROYED;
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}