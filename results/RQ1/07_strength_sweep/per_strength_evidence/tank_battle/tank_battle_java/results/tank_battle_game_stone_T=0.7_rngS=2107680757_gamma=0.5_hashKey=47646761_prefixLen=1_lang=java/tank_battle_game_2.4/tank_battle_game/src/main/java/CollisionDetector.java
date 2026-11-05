/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // This will be used in a real implementation
                    // In a real implementation, we would remove the bullet and decrease enemy health
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.getHealth(); // This will be used in a real implementation
                // In a real implementation, we would remove the bullet and decrease player health
            }
        }
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection - check if bullet position matches tank position
        // In a real implementation, this might use bounding boxes or circles
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
    
    /**
     * Checks if a tank is colliding with map boundaries.
     * 
     * @param tank The tank to check
     * @param map The map to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        java.awt.Rectangle boundaries = map.getBoundaries();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside map boundaries
        if (tankX < boundaries.x || tankX > boundaries.x + boundaries.width ||
            tankY < boundaries.y || tankY > boundaries.y + boundaries.height) {
            // Handle boundary collision - reset tank position or take other action
            // In a real implementation, this might reverse direction or stop movement
        }
    }
}