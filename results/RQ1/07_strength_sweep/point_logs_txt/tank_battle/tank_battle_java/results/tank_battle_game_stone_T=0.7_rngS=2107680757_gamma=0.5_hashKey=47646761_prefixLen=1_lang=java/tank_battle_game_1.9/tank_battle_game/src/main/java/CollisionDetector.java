/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // This will be implemented in the future
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // This will be implemented in the future
                }
            }
        }
    }
    
    /**
     * Checks if a bullet collides with a tank.
     * 
     * @param bullet Bullet to check
     * @param tank Tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection - check if bullet position matches tank position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
    
    /**
     * Checks if bullets collide with map boundaries.
     * 
     * @param bullets Array of bullets to check
     * @param map Map to check against
     */
    public void checkMapBoundaries(Bullet[] bullets, Map map) {
        if (map == null) return;
        
        Map.Rectangle boundaries = map.getBoundaries();
        int mapWidth = boundaries.getWidth();
        int mapHeight = boundaries.getHeight();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Check if bullet is outside map boundaries
            if (bullet.getX() < 0 || bullet.getX() >= mapWidth ||
                bullet.getY() < 0 || bullet.getY() >= mapHeight) {
                // Handle bullet out of bounds - remove bullet
                // In a real implementation, this might involve removing the bullet from the array
            }
        }
    }
}