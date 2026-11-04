/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on collisions.
 */
public class ScoreBoard {
    // Current game score
    private int score;

    /**
     * Constructor for the ScoreBoard class.
     */
    public ScoreBoard() {
        this.score = 0;
    }

    /**
     * Updates the game score based on detected collisions.
     * This method processes the list of collisions and updates the score accordingly.
     *
     * @param collisions list of collisions to process
     */
    public void updateScore(java.util.List<CollisionDetector.Collision> collisions) {
        // Process each collision to update score
        for (CollisionDetector.Collision collision : collisions) {
            switch (collision.getType()) {
                case BULLET_TANK:
                    // Award points for hitting a tank
                    this.score += 10;
                    break;
                case BULLET_MAP_BOUNDARY:
                    // Deduct points for bullets going out of bounds
                    this.score -= 5;
                    break;
                default:
                    // Handle unknown collision types (should not happen)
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