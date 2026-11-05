/**
 * ScoreBoard class keeps track of the game score.
 * It implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    
    // Current score
    private int score;
    
    // Default initial score
    private static final int DEFAULT_SCORE = 0;
    
    /**
     * Constructor for ScoreBoard class.
     * Initializes the score to default value.
     */
    public ScoreBoard() {
        this.score = DEFAULT_SCORE;
    }
    
    /**
     * Updates the game score based on detected collisions.
     * This method processes collision events and updates the score accordingly.
     *
     * @param collisions list of collision objects detected in the game
     */
    public void updateScore(java.util.List<CollisionDetector.Collision> collisions) {
        if (collisions == null) {
            return;
        }
        
        // Process each collision to update score
        for (CollisionDetector.Collision collision : collisions) {
            switch (collision.getType()) {
                case BULLET_ENEMY:
                    // Award points for destroying an enemy
                    score += 100;
                    break;
                case PLAYER_ENEMY:
                    // Deduct points for player collision with enemy
                    score -= 50;
                    break;
                case BULLET_MAP:
                    // Deduct points for bullet going out of bounds
                    score -= 10;
                    break;
                default:
                    // No score change for unknown collision types
                    break;
            }
        }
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
}