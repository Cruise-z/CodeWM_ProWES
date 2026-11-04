/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, enemies, player tank, and map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map bounds
            if (!isWithinBounds(bullet, boundaries)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemies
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
                    
                    // Remove bullet on hit
                    bullets[i] = null;
                    
                    // Remove dead enemy
                    if (enemy.getHealth() <= 0) {
                        enemies[j] = null;
                    }
                    
                    // Break inner loop since bullet is destroyed
                    break;
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet on hit
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @param boundaries the map boundaries
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Map.Rectangle boundaries) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return bulletX >= boundaries.getX() && 
               bulletX <= boundaries.getX() + boundaries.getWidth() &&
               bulletY >= boundaries.getY() && 
               bulletY <= boundaries.getY() + boundaries.getHeight();
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple distance-based collision detection
        // Using squared distance to avoid expensive sqrt operation
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank has a radius of 20 for collision detection
        int collisionRadius = 20;
        int collisionRadiusSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionRadiusSquared;
    }
}