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
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    // Handle collision (e.g., reduce health, remove bullet)
                    enemy.health -= 10; // Simplified damage
                    // In a real implementation, we might remove the bullet here
                }
            }
            
            // Check collisions between bullets and player tank
            if (isColliding(bullet, player)) {
                // Handle collision (e.g., reduce health, remove bullet)
                player.health -= 10; // Simplified damage
                // In a real implementation, we might remove the bullet here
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
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if tank is outside boundaries
        if (tankX < boundaries.x || tankX > boundaries.width ||
            tankY < boundaries.y || tankY > boundaries.height) {
            // Handle boundary collision (e.g., stop movement, reset position)
            // In a real implementation, this might involve adjusting tank position
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet and tank are at the same position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
}