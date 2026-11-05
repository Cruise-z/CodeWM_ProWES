/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_DESTROYED_POINTS = 50;
    
    /**
     * Constructor initializes the score board with zero score.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the score based on game events.
     * This method handles scoring for destroyed enemies and player.
     * 
     * Note: In a real implementation, this would be called with appropriate
     * parameters to determine what type of event occurred.
     */
    public void updateScore() {
        // For this simplified implementation, we'll just increment score
        // In a full implementation, this would be called with specific events
        // and would update score accordingly based on those events
        this.score += ENEMY_DESTROYED_POINTS;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score value
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}