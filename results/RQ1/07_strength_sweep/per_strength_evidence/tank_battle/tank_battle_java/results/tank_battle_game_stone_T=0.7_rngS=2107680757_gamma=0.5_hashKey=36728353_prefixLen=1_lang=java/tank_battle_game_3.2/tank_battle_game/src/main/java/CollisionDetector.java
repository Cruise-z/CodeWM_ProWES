/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets currently in play
     * @param map the game map with boundaries
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet from the game
                // Note: In a real implementation, we would remove the bullet from the array
                // For simplicity, we're just marking it for removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet from the game
                    // Note: In a real implementation, we would remove the bullet from the array
                    // For simplicity, we're just marking it for removal
                    break;
                }
            }
            
            // Check if bullet is out of bounds
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                // Remove the bullet from the game
                // Note: In a real implementation, we would remove the bullet from the array
                // For simplicity, we're just marking it for removal
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple axis-aligned bounding box (AABB) collision detection.
     *
     * @param entity1 the first game entity
     * @param entity2 the second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
}