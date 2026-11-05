/**
 * CollisionDetector class handles the detection of collisions between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets array of active bullets in the game
     * @param enemies array of enemy tanks
     * @param player player tank
     * @param map game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check collision with map boundaries
            if (!isWithinBounds(bullet, mapBounds)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null enemies
                if (enemy == null) {
                    continue;
                }
                
                // Check if bullet hits enemy
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @param mapBounds the boundaries of the map
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Rectangle mapBounds) {
        return bullet.getX() >= mapBounds.x && 
               bullet.getX() <= mapBounds.x + mapBounds.width &&
               bullet.getY() >= mapBounds.y && 
               bullet.getY() <= mapBounds.y + mapBounds.height;
    }
    
    /**
     * Checks if two game entities (bullet and tank) are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is near tank position
        // Using a small threshold for collision detection
        int collisionThreshold = 15;
        return Math.abs(bullet.getX() - tank.getX()) < collisionThreshold && 
               Math.abs(bullet.getY() - tank.getY()) < collisionThreshold;
    }
}