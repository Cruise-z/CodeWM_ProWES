/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the pure rule logic for updating scores based on collisions.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on detected collisions.
     * Implements scoring rules for different types of collisions.
     *
     * @param collisions list of collision events
     */
    public void updateScore(java.util.List<CollisionDetector.Collision> collisions) {
        // Iterate through all collisions and update score accordingly
        for (CollisionDetector.Collision collision : collisions) {
            // Get the entities involved in the collision
            CollisionDetector.Entity entity1 = collision.getEntity1();
            CollisionDetector.Entity entity2 = collision.getEntity2();
            
            // Check if collision involves a bullet and a tank
            if (entity1 instanceof Bullet && entity2 instanceof Tank) {
                // Player hits an enemy tank
                this.score += 10;
            } else if (entity1 instanceof Tank && entity2 instanceof Bullet) {
                // Enemy tank hits player
                this.score += 5;
            } else if (entity1 instanceof Bullet && entity2 instanceof Map) {
                // Bullet goes out of bounds
                this.score -= 1;
            } else if (entity1 instanceof Map && entity2 instanceof Bullet) {
                // Bullet goes out of bounds
                this.score -= 1;
            }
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