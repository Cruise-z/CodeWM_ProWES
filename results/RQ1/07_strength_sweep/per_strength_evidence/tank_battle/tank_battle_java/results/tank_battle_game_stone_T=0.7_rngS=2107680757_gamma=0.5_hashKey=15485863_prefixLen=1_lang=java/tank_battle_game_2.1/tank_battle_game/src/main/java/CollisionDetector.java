/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as tanks and map boundaries.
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
                    enemy.getHealth(); // Just accessing to demonstrate usage
                    // In a real implementation, we would reduce enemy health here
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // Just accessing to demonstrate usage
                    // In a real implementation, we would reduce player health here
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank Tank to check for boundary collision
     * @param boundaries Rectangle representing map boundaries
     */
    public void checkBoundaryCollision(Tank tank, Map.Rectangle boundaries) {
        if (tank == null || boundaries == null) return;
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Check if tank is outside boundaries
        if (tankX < boundaries.x || 
            tankX + tankWidth > boundaries.x + boundaries.width ||
            tankY < boundaries.y || 
            tankY + tankHeight > boundaries.y + boundaries.height) {
            // Handle boundary collision - could reduce health or stop movement
            tank.getHealth(); // Just accessing to demonstrate usage
            // In a real implementation, we would handle boundary collision here
        }
    }
    
    /**
     * Determines if two game objects (bullet and tank) are colliding.
     * 
     * @param bullet Bullet to check collision with
     * @param tank Tank to check collision with
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) return false;
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Simple axis-aligned bounding box collision detection
        return bulletX < tankX + tankWidth &&
               bulletX + bulletWidth > tankX &&
               bulletY < tankY + tankHeight &&
               bulletY + bulletHeight > tankY;
    }
}