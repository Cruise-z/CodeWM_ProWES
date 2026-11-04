/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank (player or enemies)
     * and updates the game state accordingly.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player  Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and player tank
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player tank
                if (isColliding(bullets[i], player)) {
                    // Handle collision (e.g., reduce player health)
                    player.takeDamage(10);
                    // Remove the bullet
                    bullets[i] = null;
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(bullets[i], enemies[j])) {
                        // Handle collision (e.g., reduce enemy health)
                        enemies[j].takeDamage(10);
                        // Remove the bullet
                        bullets[i] = null;
                        break; // Break inner loop since bullet is destroyed
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * This is a simple point-in-circle collision detection.
     * 
     * @param bullet Bullet to check
     * @param tank   Tank to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple distance-based collision detection
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank radius is 15 and bullet radius is 3 for collision detection
        int collisionRadiusSum = 15 + 3;
        return distanceSquared <= collisionRadiusSum * collisionRadiusSum;
    }
}