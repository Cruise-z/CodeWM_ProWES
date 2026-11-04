/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Constants
    private static final int DEFAULT_SCORE = 0;
    private static final int POINTS_PER_ENEMY_KILLED = 100;
    private static final int POINTS_PER_PLAYER_HIT = 50;

    /**
     * Constructor initializes the score board with a default score.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }

    /**
     * Updates the score based on game events.
     * This method is called during the game loop to update the score
     * according to the current state of the game.
     */
    public void updateScore() {
        // In a more complex implementation, this method would check
        // the current state of the game and update the score accordingly
        // For now, we'll just ensure the score remains valid
        if (score < 0) {
            score = 0;
        }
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
        return score;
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
     * Gets the points awarded for killing an enemy tank.
     *
     * @return the points per enemy killed
     */
    public int getPointsPerEnemyKilled() {
        return POINTS_PER_ENEMY_KILLED;
    }

    /**
     * Gets the points deducted for hitting the player.
     *
     * @return the points per player hit
     */
    public int getPointsPerPlayerHit() {
        return POINTS_PER_PLAYER_HIT;
    }
}