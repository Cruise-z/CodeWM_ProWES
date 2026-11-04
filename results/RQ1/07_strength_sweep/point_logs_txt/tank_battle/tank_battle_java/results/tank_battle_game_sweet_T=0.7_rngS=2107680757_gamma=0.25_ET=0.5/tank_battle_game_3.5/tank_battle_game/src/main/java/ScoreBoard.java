/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the core scoring logic for the tank game.
 */
public class ScoreBoard {
    // Current score
    private int score;
    
    // Score constants
    private static final int POINTS_PER_ENEMY_DESTROYED = 100;
    private static final int POINTS_PER_PLAYER_HIT = -50;
    
    /**
     * Constructor initializes the score board with a default score of zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on detected collisions.
     * This method processes the collisions and adjusts the score accordingly.
     * 
     * @param collisions Array of collision events to process
     */
    public void updateScore(CollisionDetector.Collision[] collisions) {
        // Process each collision event
        for (CollisionDetector.Collision collision : collisions) {
            if (collision == null) {
                continue;
            }
            
            // Handle different types of collisions
            switch (collision.getType()) {
                case ENEMY_DESTROYED:
                    // Award points for destroying an enemy
                    this.score += POINTS_PER_ENEMY_DESTROYED;
                    break;
                case PLAYER_HIT:
                    // Deduct points when player is hit
                    this.score += POINTS_PER_PLAYER_HIT;
                    break;
                default:
                    // No score change for other collision types
                    break;
            }
        }
    }
    
    /**
     * Get the current score.
     * 
     * @return The current score
     */
    public int getScore() {
        return this.score;
    }
    
    /**
     * Reset the score to zero.
     */
    public void resetScore() {
        this.score = 0;
    }
}