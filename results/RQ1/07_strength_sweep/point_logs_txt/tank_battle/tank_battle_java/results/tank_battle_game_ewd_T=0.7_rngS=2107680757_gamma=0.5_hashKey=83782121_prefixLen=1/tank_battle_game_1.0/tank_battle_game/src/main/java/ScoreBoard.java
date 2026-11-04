/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor initializes the scoreboard with default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * In a real implementation, this method would be called with appropriate parameters
     * to reflect game events like enemy destruction or player hits.
     */
    public void updateScore() {
        // This is a placeholder implementation
        // In a more complex game, this would calculate score based on game events
        // For now, we'll just keep the score as is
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
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Sets the score to a specific value.
     *
     * @param score the new score value
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Gets the points awarded for destroying an enemy.
     *
     * @return points per enemy destroyed
     */
    public int getPointsPerEnemyDestroyed() {
        return POINTS_PER_ENEMY_DESTROYED;
    }

    /**
     * Gets the points deducted for hitting the player.
     *
     * @return points deducted per player hit
     */
    public int getPointsPerPlayerHit() {
        return POINTS_PER_PLAYER_HIT;
    }
}