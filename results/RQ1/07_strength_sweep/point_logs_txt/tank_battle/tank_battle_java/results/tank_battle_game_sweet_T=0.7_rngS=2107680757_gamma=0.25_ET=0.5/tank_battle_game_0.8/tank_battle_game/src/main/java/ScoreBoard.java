/**
 * ScoreBoard class keeps track of the game score.
 * It updates the score based on game events such as tank destructions.
 */
public class ScoreBoard {
    // Current game score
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
     * Update the game score based on game events.
     * This method is called during the game loop to update the score.
     */
    public void updateScore() {
        // In a more complex game, this method would contain logic
        // to calculate score based on various game events.
        // For now, we'll just keep the score as is since no specific
        // event handling is implemented in the current design.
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
        this.score = DEFAULT_SCORE;
    }

    /**
     * Award points for destroying an enemy tank.
     */
    public void awardPointsForEnemyDestroyed() {
        this.score += POINTS_PER_ENEMY_DESTROYED;
    }

    /**
     * Deduct points for player being hit.
     */
    public void deductPointsForPlayerHit() {
        this.score -= POINTS_PER_PLAYER_HIT;
        // Ensure score doesn't go below zero
        if (this.score < 0) {
            this.score = 0;
        }
    }
}