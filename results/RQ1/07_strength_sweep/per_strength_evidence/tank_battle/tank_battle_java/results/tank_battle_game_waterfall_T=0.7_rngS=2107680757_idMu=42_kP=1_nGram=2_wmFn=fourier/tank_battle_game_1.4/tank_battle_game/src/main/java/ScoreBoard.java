/**
 * ScoreBoard class keeps track of the game score.
 * It updates the score based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Constructor initializes the score board with zero points.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * In a real implementation, this method would be called with appropriate event parameters.
     * For now, it demonstrates the basic concept of score updating.
     */
    public void updateScore() {
        // This method could be enhanced to accept events or parameters
        // to determine how the score should be updated
        // For now, we'll just demonstrate the concept
    }

    /**
     * Adds points to the current score.
     * 
     * @param points the number of points to add
     */
    public void addPoints(int points) {
        this.score += points;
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