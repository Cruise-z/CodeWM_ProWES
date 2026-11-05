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
     * @param map The game map boundaries
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Handle collision with player
                player.takeDamage(10); // Reduce player health by 10
                // Remove the bullet since it hit something
                // Note: In a real implementation, we'd need a mechanism to remove the bullet
                // For now, we just mark it as handled
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(enemy, bullet)) {
                    // Handle collision with enemy
                    enemy.takeDamage(10); // Reduce enemy health by 10
                    // Remove the bullet since it hit something
                    // Note: In a real implementation, we'd need a mechanism to remove the bullet
                    break;
                }
            }
            
            // Check if bullet is out of map bounds
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                // Remove the bullet since it went out of bounds
                // Note: In a real implementation, we'd need a mechanism to remove the bullet
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This method uses axis-aligned bounding box (AABB) collision detection.
     * 
     * @param entity1 First game entity (tank or bullet)
     * @param entity2 Second game entity (tank or bullet)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getHeight() + entity1.getY() > entity2.getY();
    }
}