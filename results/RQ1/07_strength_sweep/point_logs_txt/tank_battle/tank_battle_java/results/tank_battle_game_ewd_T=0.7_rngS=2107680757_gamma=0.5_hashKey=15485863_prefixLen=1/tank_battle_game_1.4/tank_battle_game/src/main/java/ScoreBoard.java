/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;
    
    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on game events.
     * In a real implementation, this method would be called with appropriate events.
     */
    public void updateScore() {
        // In a real implementation, this would be triggered by game events
        // For now, we'll just keep the score as is
        // This method exists to satisfy the contract in the design
    }
    
    /**
     * Add points to the current score.
     * 
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }
    
    /**
     * Get the current score.
     * 
     * @return current score value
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