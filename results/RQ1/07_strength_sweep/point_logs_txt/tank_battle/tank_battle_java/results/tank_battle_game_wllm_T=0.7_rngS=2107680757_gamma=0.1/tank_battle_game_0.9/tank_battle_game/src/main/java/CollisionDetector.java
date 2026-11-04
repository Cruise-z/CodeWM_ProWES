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
                    // Handle collision (e.g., reduce health, remove bullet)
                    enemy.health -= 25; // Simple damage
                    // In a real implementation, we might want to remove the bullet here
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision (e.g., reduce health, remove bullet)
                player.health -= 25; // Simple damage
                // In a real implementation, we might want to remove the bullet here
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map to check against
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check each tank for boundary collisions
        for (Tank tank : tanks) {
            if (tank == null) {
                continue;
            }
            
            // Check if tank position is outside boundaries
            if (!boundaries.contains(tank.getX(), tank.getY())) {
                // Handle boundary collision (e.g., prevent movement outside boundaries)
                // In a real implementation, we might adjust tank position or handle differently
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection using distance
        // In a real implementation, this could be more sophisticated
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume a collision radius for simplicity
        int collisionRadius = 20; // pixels
        
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}