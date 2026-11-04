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
     * @param bullets Array of active bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param scoreBoard The score board to update when collisions occur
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
                player.takeDamage(10); // Reduce player health
                scoreBoard.updateScore(10); // Increase score for hitting player
                continue; // Skip further collision checks for this bullet
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    enemy.takeDamage(10); // Reduce enemy health
                    scoreBoard.updateScore(100); // Increase score for hitting enemy
                    break; // Break inner loop as bullet is destroyed after hit
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is colliding with a tank.
     * Collision is determined by proximity of positions.
     *
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is close to tank position
        // Using a small threshold for collision detection
        int threshold = 10;
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Calculate distance between bullet and tank
        int deltaX = Math.abs(bulletX - tankX);
        int deltaY = Math.abs(bulletY - tankY);
        
        // If distance is less than threshold, consider it a collision
        return (deltaX < threshold && deltaY < threshold);
    }
}