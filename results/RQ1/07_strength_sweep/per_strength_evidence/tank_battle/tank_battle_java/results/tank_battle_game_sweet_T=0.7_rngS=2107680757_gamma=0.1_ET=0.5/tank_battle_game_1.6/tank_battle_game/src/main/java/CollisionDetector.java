/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank and handles the collision response.
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player  the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision (e.g., reduce health, remove bullet)
                    enemy.health -= 25; // Simple damage
                    // In a real implementation, we might mark the bullet for removal
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision (e.g., reduce health, remove bullet)
                player.health -= 25; // Simple damage
                // In a real implementation, we might mark the bullet for removal
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * This method checks if any tank has moved outside the map boundaries.
     *
     * @param tanks array of tanks to check for boundary collisions
     * @param map   the game map containing boundaries
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank == null) {
                continue;
            }
            
            // Check if tank is outside map boundaries
            if (tank.getX() < boundaries.getX() || 
                tank.getX() > boundaries.getX() + boundaries.getWidth() ||
                tank.getY() < boundaries.getY() || 
                tank.getY() > boundaries.getY() + boundaries.getHeight()) {
                // Handle boundary collision (e.g., stop movement, reset position)
                // In a real implementation, we might adjust tank position or reduce health
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple implementation assuming rectangular collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple collision detection based on positions
        // In a real implementation, this might involve more complex geometry
        return Math.abs(entity1.getX() - entity2.getX()) < 20 && 
               Math.abs(entity1.getY() - entity2.getY()) < 20;
    }
    
    /**
     * Interface for game entities that can be checked for collisions.
     * This interface ensures consistent access to position data for collision detection.
     */
    private interface GameEntity {
        int getX();
        int getY();
    }
}