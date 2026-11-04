/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * bullets and tanks, and updating the score accordingly.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the score board when collisions occur.
     *
     * @param bullets array of active bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param scoreBoard the score board to update
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, ScoreBoard scoreBoard) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision with player
                scoreBoard.updateScore(10); // Player hit - award points
                // In a real implementation, we might reduce player health here
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    scoreBoard.updateScore(50); // Enemy hit - award more points
                    // In a real implementation, we might reduce enemy health here
                    break; // Break after first collision to avoid double counting
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * This is a simple point-in-rectangle collision detection.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is within tank bounds
        // For simplicity, we'll consider tank as a point (bullet position)
        // In a real game, this would be more sophisticated
        return (bullet.getX() == tank.getX() && bullet.getY() == tank.getY());
    }
}