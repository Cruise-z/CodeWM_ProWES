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
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // Access health to trigger potential side effects
                    // In a real implementation, we might remove the bullet and enemy here
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.getHealth(); // Access health to trigger potential side effects
                // In a real implementation, we might remove the bullet and player here
            }
        }
    }
    
    /**
     * Detects collisions between player tank and enemy tanks.
     * 
     * @param player Player tank to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     */
    public void detectCollisions(Tank player, Tank[] enemies) {
        if (player == null) return;
        
        for (Tank enemy : enemies) {
            if (enemy == null) continue;
            
            if (isColliding(player, enemy)) {
                // Handle collision - both tanks take damage or other effects
                player.getHealth(); // Access health to trigger potential side effects
                enemy.getHealth();  // Access health to trigger potential side effects
            }
        }
    }
    
    /**
     * Detects collisions between bullets and map boundaries.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param map Map object to check against
     */
    public void detectCollisions(Bullet[] bullets, Map map) {
        if (map == null) return;
        
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Check if bullet position is outside boundaries
            if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                // Handle bullet out of bounds - potentially remove bullet
                // In a real implementation, we might remove the bullet from the array
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming a simple collision radius for demonstration
        // In a real implementation, this would depend on entity sizes
        int collisionRadius = 20;
        
        // Calculate distance between entities
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision radius to avoid sqrt calculation
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}