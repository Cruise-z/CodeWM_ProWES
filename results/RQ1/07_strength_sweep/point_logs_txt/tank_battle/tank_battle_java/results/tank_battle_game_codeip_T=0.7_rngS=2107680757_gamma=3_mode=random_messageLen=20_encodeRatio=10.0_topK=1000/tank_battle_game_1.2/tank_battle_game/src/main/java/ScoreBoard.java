/**
 * ScoreBoard class keeps track of the game score.
 * It handles updating and managing the score based on game events.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;
    private static final int INITIAL_SCORE = 0;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = INITIAL_SCORE;
    }

    /**
     * Updates the score based on game events.
     * In a real implementation, this method would be called with specific events.
     */
    public void updateScore() {
        // This is a placeholder implementation
        // In a full implementation, this would process game events
        // and update the score accordingly
    }

    /**
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Gets the current score.
     *
     * @return current score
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