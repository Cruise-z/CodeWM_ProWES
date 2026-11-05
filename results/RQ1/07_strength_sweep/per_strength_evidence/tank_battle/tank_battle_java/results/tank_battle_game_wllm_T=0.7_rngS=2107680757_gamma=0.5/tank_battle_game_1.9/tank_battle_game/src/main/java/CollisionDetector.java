/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param player The player's tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets currently in play
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision with player
                player.takeDamage(10); // Reduce player health
                // Remove bullet from play
                // Note: Actual removal would require array manipulation
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    enemy.takeDamage(10); // Reduce enemy health
                    // Remove bullet from play
                    // Note: Actual removal would require array manipulation
                    break;
                }
            }
        }
        
        // Check if bullets are out of bounds
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet from play
                // Note: Actual removal would require array manipulation
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This method uses axis-aligned bounding box (AABB) collision detection.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getHeight() + entity1.getY() > entity2.getY();
    }
}