/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic for the tank game.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the game score based on game events.
     * This method currently does nothing in this simplified implementation,
     * but can be extended to handle various scoring events.
     */
    public void updateScore() {
        // In a more complex implementation, this method would process
        // game events and update the score accordingly
        // For now, we'll leave it as a placeholder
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
     * Adds points to the current score.
     *
     * @param points the points to add
     */
    public void addPoints(int points) {
        this.score += points;
    }

    /**
     * Sets the score to a specific value.
     *
     * @param score the score to set
     */
    public void setScore(int score) {
        this.score = score;
    }

    /**
     * Gets the points awarded for destroying an enemy tank.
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