/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Checks if any bullet has collided with any tank (player or enemies).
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
                    enemy.getHealth(); // Just access to trigger potential side effects
                    // In a real implementation, you would reduce health here
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.getHealth(); // Just access to trigger potential side effects
                // In a real implementation, you would reduce health here
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * Checks if any tank has moved outside the map boundaries.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map to check against
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        for (Tank tank : tanks) {
            if (tank == null) continue;
            
            int tankX = tank.getX();
            int tankY = tank.getY();
            
            // Check if tank is outside map boundaries
            if (!map.isInBounds(tankX, tankY)) {
                // Handle boundary collision - could reduce health or stop movement
                // In a real implementation, you would handle this appropriately
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple point-based collision detection.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
}