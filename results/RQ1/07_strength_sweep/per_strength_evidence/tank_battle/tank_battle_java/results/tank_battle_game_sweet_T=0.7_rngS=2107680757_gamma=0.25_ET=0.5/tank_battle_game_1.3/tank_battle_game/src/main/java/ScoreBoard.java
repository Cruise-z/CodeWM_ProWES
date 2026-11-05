/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on collisions.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    // Score increments for different collision types
    private static final int ENEMY_DESTROYED_SCORE = 100;
    private static final int PLAYER_DESTROYED_SCORE = 50;
    private static final int BULLET_OUT_OF_BOUNDS_SCORE = 10;

    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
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
        // Process each collision to determine score changes
        for (CollisionDetector.Collision collision : collisions) {
            // Get the entities involved in the collision
            CollisionDetector.Entity entity1 = collision.getEntity1();
            CollisionDetector.Entity entity2 = collision.getEntity2();
            
            // Check if collision involves a bullet and map boundary (out of bounds)
            if (entity1 instanceof Bullet && entity2 == null) {
                // Bullet went out of bounds - reduce score
                this.score -= BULLET_OUT_OF_BOUNDS_SCORE;
            } else if (entity1 instanceof Bullet && entity2 instanceof Tank) {
                // Bullet hit a tank - increase score
                this.score += ENEMY_DESTROYED_SCORE;
            } else if (entity1 instanceof Tank && entity2 instanceof Bullet) {
                // Tank hit by bullet - increase score
                this.score += ENEMY_DESTROYED_SCORE;
            } else if (entity1 instanceof Tank && entity2 == null) {
                // Player tank destroyed - reduce score
                this.score -= PLAYER_DESTROYED_SCORE;
            } else if (entity1 == null && entity2 instanceof Tank) {
                // Player tank destroyed - reduce score
                this.score -= PLAYER_DESTROYED_SCORE;
            }
        }
        
        // Ensure score doesn't go below zero
        if (this.score < 0) {
            this.score = 0;
        }
    }

    /**
     * Gets the current game score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }
}