/**
 * ScoreBoard class keeps track of the game score.
 * It implements the scoring logic based on collision events.
 */
public class ScoreBoard {
    // Current score of the game
    private int score;
    
    // Points awarded for different types of collisions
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
     * Updates the game score based on collision events.
     * This method processes a list of collisions and adjusts the score accordingly.
     *
     * @param collisions list of collision events to process
     */
    public void updateScore(java.util.List<CollisionDetector.Collision> collisions) {
        // Process each collision to update score
        for (CollisionDetector.Collision collision : collisions) {
            switch (collision.getType()) {
                case BULLET_ENEMY:
                    // Player destroys an enemy tank
                    this.score += ENEMY_DESTROYED_POINTS;
                    break;
                case BULLET_PLAYER:
                    // Player gets hit by enemy bullet
                    this.score += PLAYER_HIT_POINTS;
                    break;
                case BULLET_BOUNDARY:
                    // Bullet goes out of bounds
                    this.score += BULLET_OUT_OF_BOUNDS_POINTS;
                    break;
                case TANK_BOUNDARY:
                    // Tank goes out of bounds (if applicable)
                    // No score change for this type in current implementation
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
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}