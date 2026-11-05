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
        // Placeholder for score update logic
        // In a real implementation, this would be triggered by game events
        // For now, we'll just ensure the score remains valid
        if (score < 0) {
            score = 0;
        }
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
        this.score = DEFAULT_SCORE;
    }

    /**
     * Awards points for destroying an enemy tank.
     */
    public void awardPointsForEnemyDestroyed() {
        this.score += POINTS_PER_ENEMY_DESTROYED;
    }

    /**
     * Awards points for hitting the player tank.
     */
    public void awardPointsForPlayerHit() {
        this.score += POINTS_PER_PLAYER_HIT;
    }
}