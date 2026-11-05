/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic based on collisions detected by CollisionDetector.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Constants for scoring
    private static final int ENEMY_DESTROYED_POINTS = 100;
    private static final int PLAYER_HIT_POINTS = -50;
    private static final int BULLET_OUT_OF_BOUNDS_POINTS = -10;

    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the score based on the collisions detected.
     * This method processes each collision and updates the score accordingly.
     *
     * @param collisions List of collisions detected in the game
     */
    public void updateScore(java.util.List<CollisionDetector.Collision> collisions) {
        // Process each collision to update the score
        for (CollisionDetector.Collision collision : collisions) {
            switch (collision.getType()) {
                case BULLET_ENEMY:
                    // Player destroys an enemy tank
                    this.score += ENEMY_DESTROYED_POINTS;
                    break;
                case BULLET_PLAYER:
                    // Player gets hit by a bullet
                    this.score += PLAYER_HIT_POINTS;
                    break;
                case BULLET_BOUNDARY:
                    // Bullet goes out of bounds
                    this.score += BULLET_OUT_OF_BOUNDS_POINTS;
                    break;
                case TANK_BOUNDARY:
                    // Tank goes out of bounds (if applicable)
                    // No points change for this type in current implementation
                    break;
                default:
                    // Unknown collision type - ignore
                    break;
            }
        }
    }

    /**
     * Gets the current score of the game.
     *
     * @return Current score
     */
    public int getScore() {
        return this.score;
    }
}