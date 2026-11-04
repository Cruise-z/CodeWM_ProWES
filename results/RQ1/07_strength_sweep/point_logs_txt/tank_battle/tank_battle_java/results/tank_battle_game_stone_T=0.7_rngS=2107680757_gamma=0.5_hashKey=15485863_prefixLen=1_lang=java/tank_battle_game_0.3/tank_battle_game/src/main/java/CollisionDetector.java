/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        // Handle collision - reduce enemy health
                        enemy.getHealth(); // Just accessing to show usage
                        // In a full implementation, we would reduce health here
                    }
                }
                
                // Check collision with player tank
                if (player != null && isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // Just accessing to show usage
                    // In a full implementation, we would reduce health here
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank The tank to check for boundary collision
     * @param map The map to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if tank is outside boundaries
        if (!boundaries.contains(tankX, tankY)) {
            // Handle boundary collision
            // In a full implementation, we would adjust tank position or handle death
        }
    }
    
    /**
     * Determines if two game entities (bullet and tank) are colliding.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return false;
        }
        
        // Simple collision detection based on position proximity
        // In a real implementation, this might use more sophisticated collision shapes
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Define collision threshold (distance within which collision occurs)
        final int COLLISION_THRESHOLD = 20;
        
        // Calculate distance between bullet and tank
        int deltaX = bulletX - tankX;
        int deltaY = bulletY - tankY;
        int distanceSquared = deltaX * deltaX + deltaY * deltaY;
        
        // Compare with squared threshold to avoid expensive sqrt calculation
        return distanceSquared <= COLLISION_THRESHOLD * COLLISION_THRESHOLD;
    }
}