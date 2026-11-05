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
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.takeDamage(10); // Reduce player health
                // In a real implementation, we might remove the bullet here
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    enemy.takeDamage(10); // Reduce enemy health
                    // In a real implementation, we might remove the bullet here
                }
            }
        }
    }
    
    /**
     * Detects boundary collision between a tank and the map.
     * 
     * @param tank The tank to check for boundary collision
     * @param map The map to check against
     */
    public void detectBoundaryCollision(Tank tank, Map map) {
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if tank is outside map boundaries
        if (tankX < boundaries.x || tankX > boundaries.x + boundaries.width ||
            tankY < boundaries.y || tankY > boundaries.y + boundaries.height) {
            // Handle boundary collision (e.g., stop tank or wrap around)
            // For simplicity, we'll just reduce tank health
            tank.takeDamage(5);
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection using distance
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Calculate squared distance to avoid sqrt calculation
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume collision if distance is less than a threshold (e.g., 10 units)
        return distanceSquared < 100; // 10^2
    }
}