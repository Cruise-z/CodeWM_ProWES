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
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision (e.g., reduce health, remove bullet)
                    enemy.health -= 10; // Example damage
                    // In a real implementation, we might remove the bullet here
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision (e.g., reduce health, remove bullet)
                player.health -= 10; // Example damage
                // In a real implementation, we might remove the bullet here
            }
        }
    }
    
    /**
     * Detects boundary collisions between a tank and the map.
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
            // Handle boundary collision (e.g., prevent moving outside)
            // In a real implementation, we might adjust tank position or reduce health
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a small size (e.g., 10x10 pixels)
        int size = 10;
        
        return (x1 < x2 + size && x1 + size > x2 &&
                y1 < y2 + size && y1 + size > y2);
    }
}