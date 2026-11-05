/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for determining when game objects intersect.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                if (isColliding(player, enemy)) {
                    // Handle player-enemy collision
                    player.takeDamage(10);
                    enemy.takeDamage(10);
                }
            }
        }
        
        // Check bullet collisions
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check bullet-map boundary collision
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                // Note: Actual removal would require array manipulation
                continue;
            }
            
            // Check bullet-enemy collisions
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(bullet, enemy)) {
                        // Handle bullet-enemy hit
                        enemy.takeDamage(25);
                        // Note: Bullet removal logic would go here
                    }
                }
            }
            
            // Check bullet-player collision
            if (isColliding(bullet, player)) {
                // Handle bullet-player hit
                player.takeDamage(20);
                // Note: Bullet removal logic would go here
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This method uses axis-aligned bounding box (AABB) collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getHeight() + entity1.getY() > entity2.getY();
    }
}