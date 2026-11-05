/**
 * ScoreBoard class keeps track of the game score.
 * This class implements the scoring logic based on collisions detected.
 */
public class ScoreBoard {
    // Current game score
    private int score;
    
    /**
     * Default constructor for the ScoreBoard class.
     * Initializes the score to zero.
     */
    public ScoreBoard() {
        this.score = 0;
    }
    
    /**
     * Updates the game score based on collisions.
     * Each collision with an enemy tank increases the score by 10 points.
     * Each collision with a bullet that goes out of bounds decreases the score by 5 points.
     *
     * @param collisions list of collisions detected in the current frame
     */
    public void updateScore(java.util.List<Collision> collisions) {
        // Process each collision to update the score
        for (Collision collision : collisions) {
            // Check if the collision involves an enemy tank
            if (collision.getEntity1() instanceof Tank && 
                collision.getEntity2() instanceof Tank) {
                // Both entities are tanks - check if one is an enemy
                Tank tank1 = (Tank) collision.getEntity1();
                Tank tank2 = (Tank) collision.getEntity2();
                
                // If one of them is the player, we don't award points for tank-tank collisions
                // For simplicity, we'll assume that collisions between player and enemies count
                // But since this is a simplified example, we'll just add points for any enemy hit
                if (tank1.getHealth() > 0 && tank2.getHealth() > 0) {
                    // Add points for destroying an enemy
                    this.score += 10;
                }
            } else if (collision.getEntity1() instanceof Bullet) {
                // Bullet collided with something
                if (collision.getEntity2() instanceof Tank) {
                    // Bullet hit a tank - increase score
                    this.score += 10;
                } else if (collision.getEntity2() instanceof Map) {
                    // Bullet went out of bounds - decrease score
                    this.score -= 5;
                }
            } else if (collision.getEntity2() instanceof Bullet) {
                // Bullet collided with something
                if (collision.getEntity1() instanceof Tank) {
                    // Bullet hit a tank - increase score
                    this.score += 10;
                } else if (collision.getEntity1() instanceof Map) {
                    // Bullet went out of bounds - decrease score
                    this.score -= 5;
                }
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