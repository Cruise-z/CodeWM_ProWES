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
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    // Handle collision (e.g., reduce enemy health)
                    enemy.health -= 25; // Simple damage value
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision (e.g., reduce player health)
                player.health -= 25; // Simple damage value
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank The tank to check
     * @param boundaries The map boundaries
     */
    public void checkBoundaryCollision(Tank tank, java.awt.Rectangle boundaries) {
        // Check if tank is outside the boundaries
        if (tank.getX() < boundaries.x || 
            tank.getX() > boundaries.x + boundaries.width ||
            tank.getY() < boundaries.y || 
            tank.getY() > boundaries.y + boundaries.height) {
            // Handle boundary collision (e.g., stop tank or wrap around)
            // For simplicity, we'll just stop the tank at the boundary
            if (tank.getX() < boundaries.x) {
                tank.x = boundaries.x;
            }
            if (tank.getX() > boundaries.x + boundaries.width) {
                tank.x = boundaries.x + boundaries.width;
            }
            if (tank.getY() < boundaries.y) {
                tank.y = boundaries.y;
            }
            if (tank.getY() > boundaries.y + boundaries.height) {
                tank.y = boundaries.y + boundaries.height;
            }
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
        // Simple collision detection using distance
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume a simple collision radius for both bullet and tank
        int collisionRadius = 20; // Adjust as needed
        
        return distanceSquared < collisionRadius * collisionRadius;
    }
}