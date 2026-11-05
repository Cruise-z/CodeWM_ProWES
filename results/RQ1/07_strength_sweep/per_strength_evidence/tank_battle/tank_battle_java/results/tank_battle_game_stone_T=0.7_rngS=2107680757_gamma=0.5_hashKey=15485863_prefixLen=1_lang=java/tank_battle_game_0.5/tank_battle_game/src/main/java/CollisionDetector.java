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
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove the bullet (it hit something)
                    // Note: Actual removal would require array manipulation
                    // This is a simplified representation
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove the bullet (it hit something)
                // Note: Actual removal would require array manipulation
                // This is a simplified representation
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank The tank to check for boundary collision
     * @param map The map whose boundaries to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        java.awt.Rectangle boundaries = map.getBoundaries();
        java.awt.Rectangle tankBounds = new java.awt.Rectangle(
            tank.getX(), 
            tank.getY(), 
            40, // Tank width
            40  // Tank height
        );
        
        // Check if tank is outside map boundaries
        if (!boundaries.contains(tankBounds)) {
            // Adjust tank position to stay within boundaries
            int newX = Math.max(boundaries.x, Math.min(boundaries.x + boundaries.width - 40, tank.getX()));
            int newY = Math.max(boundaries.y, Math.min(boundaries.y + boundaries.height - 40, tank.getY()));
            
            // In a real implementation, you might want to adjust tank position
            // For now, we'll just log that a boundary collision occurred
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
        java.awt.Rectangle bulletBounds = new java.awt.Rectangle(
            bullet.getX(), 
            bullet.getY(), 
            bullet.getWidth(), 
            bullet.getHeight()
        );
        
        java.awt.Rectangle tankBounds = new java.awt.Rectangle(
            tank.getX(), 
            tank.getY(), 
            40, // Tank width
            40  // Tank height
        );
        
        return bulletBounds.intersects(tankBounds);
    }
}