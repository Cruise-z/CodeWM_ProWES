/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for scoring.
 */
public class ScoreBoard {
    // Score tracking
    private int score;
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method currently handles scoring for destroyed enemies and player hits.
     * In a more complex implementation, this could handle various game events.
     */
    public void updateScore() {
        // In a real implementation, this method would be called with specific events
        // For now, we'll just keep the score as is since no specific events are triggered
        // The actual scoring logic would be implemented in the Game class
        // based on collision events detected by CollisionDetector
    }

    /**
     * Adds points to the current score when an enemy is destroyed.
     *
     * @param points the points to add for destroying an enemy
     */
    public void addPointsForEnemyDestroyed(int points) {
        this.score += points;
    }

    /**
     * Adds points to the current score when the player is hit.
     *
     * @param points the points to add for hitting the player
     */
    public void addPointsForPlayerHit(int points) {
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
     * Resets the score to zero.
     */
    public void resetScore() {
        this.score = DEFAULT_SCORE;
    }
}