/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Default constructor for ScoreBoard class.
     * Initializes score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * For example, when an enemy is destroyed or player is hit.
     */
    public void updateScore() {
        // In a more complex implementation, this method would check
        // game state and update score accordingly
        // For now, we'll just ensure the score remains valid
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
     * Subtracts points from the current score.
     *
     * @param points the number of points to subtract
     */
    public void subtractPoints(int points) {
        this.score -= points;
        // Ensure score doesn't go below zero
        if (this.score < 0) {
            this.score = 0;
        }
    }

    /**
     * Gets the current score.
     *
     * @return current score
     */
    public int getScore() {
        return score;
    }

    /**
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Gets the points awarded for killing an enemy tank.
     *
     * @return points per enemy killed
     */
    public int getPointsPerEnemyKilled() {
        return POINTS_PER_ENEMY_KILLED;
    }

    /**
     * Gets the points deducted for player being hit.
     *
     * @return points deducted per player hit
     */
    public int getPointsPerPlayerHit() {
        return POINTS_PER_PLAYER_HIT;
    }
}