/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating and managing the score based on game events.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_DAMAGE_TAKEN = -50;

    /**
     * Constructor initializes the score board with a default score of 0.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In a more complex implementation, this method would take parameters
     * to determine how the score should be updated.
     */
    public void updateScore() {
        // For now, we'll just increment the score by a fixed amount
        // In a real implementation, this would be based on game events
        this.score += POINTS_PER_ENEMY_KILLED;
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
     * Sets the score to a specific value.
     * 
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }
}