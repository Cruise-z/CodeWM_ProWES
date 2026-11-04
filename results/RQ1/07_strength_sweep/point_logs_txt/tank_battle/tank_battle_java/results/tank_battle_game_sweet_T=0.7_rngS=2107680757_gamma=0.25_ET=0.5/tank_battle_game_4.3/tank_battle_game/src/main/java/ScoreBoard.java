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
     * parameters to determine what event occurred and how much to score.
     */
    public void updateScore() {
        // Placeholder for actual scoring logic
        // In a full implementation, this would be called with specific events
        // such as enemy destruction or player damage
        
        // For now, we'll leave this empty as the actual scoring logic
        // would depend on the results of collision detection
    }
    
    /**
     * Increases the score by points for destroying an enemy.
     * 
     * @param points Points to add for destroying an enemy
     */
    public void increaseScoreForEnemy(int points) {
        this.score += points;
    }
    
    /**
     * Decreases the score by points for player destruction.
     * 
     * @param points Points to subtract for player destruction
     */
    public void decreaseScoreForPlayer(int points) {
        this.score -= points;
    }
    
    /**
     * Gets the current score.
     * 
     * @return Current score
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