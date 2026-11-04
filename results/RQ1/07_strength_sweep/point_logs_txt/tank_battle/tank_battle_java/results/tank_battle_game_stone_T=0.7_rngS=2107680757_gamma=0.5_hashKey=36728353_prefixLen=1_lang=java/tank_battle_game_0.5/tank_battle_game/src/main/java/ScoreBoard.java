/**
 * ScoreBoard class keeps track of the game score.
 * It updates the score based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Constants for scoring
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_DESTROYED = 500;

    /**
     * Constructor initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on game events.
     * This method should be called after collisions are detected and processed.
     */
    public void updateScore() {
        // In a more complex implementation, this method would check
        // the game state and update the score accordingly.
        // For now, we'll keep it simple and just ensure the score remains valid.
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
     * @return the current score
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