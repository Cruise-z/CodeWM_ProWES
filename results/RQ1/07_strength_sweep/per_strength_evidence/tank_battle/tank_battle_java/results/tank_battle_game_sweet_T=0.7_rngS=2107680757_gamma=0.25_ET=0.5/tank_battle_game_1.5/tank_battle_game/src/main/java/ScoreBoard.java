/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic based on collisions detected by CollisionDetector.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Score constants
    private static final int SCORE_PER_ENEMY_DESTROYED = 100;
    private static final int SCORE_PER_PLAYER_HIT = -50;
    private static final int SCORE_PER_BULLET_DESTROYED = -10;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on collisions detected.
     * This method processes the list of collisions and adjusts the score accordingly.
     *
     * @param collisions list of collisions detected in the current frame
     */
    public void updateScore(java.util.List<CollisionDetector.Collision> collisions) {
        if (collisions == null) {
            return;
        }
        
        for (CollisionDetector.Collision collision : collisions) {
            switch (collision.getType()) {
                case TANK_TO_TANK:
                    // When an enemy tank is hit by player, player gets points
                    // When player hits enemy, enemy loses health (handled elsewhere)
                    // For simplicity, we'll assume player destroys enemy
                    this.score += SCORE_PER_ENEMY_DESTROYED;
                    break;
                case TANK_TO_BULLET:
                    // When player is hit by enemy bullet, player loses points
                    // When enemy is hit by player bullet, enemy loses health (handled elsewhere)
                    // For simplicity, we'll assume player gets hit by bullet
                    this.score += SCORE_PER_PLAYER_HIT;
                    break;
                case BULLET_TO_BOUNDARY:
                    // When bullet goes out of bounds, player loses points
                    this.score += SCORE_PER_BULLET_DESTROYED;
                    break;
                default:
                    // Unknown collision type, ignore
                    break;
            }
        }
    }

    /**
     * Gets the current game score.
     *
     * @return current score
     */
    public int getScore() {
        return this.score;
    }
}