/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, as well as bullets and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks
        checkBulletTankCollisions(player, enemies, bullets);
        
        // Check collisions between bullets and map boundaries
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between bullets and tanks (both player and enemies).
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     */
    private void checkBulletTankCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
        // Check collisions with player tank
        for (Bullet bullet : bullets) {
            if (bullet != null && isColliding(player, bullet)) {
                // Handle player hit
                player.takeDamage(10);
            }
        }
        
        // Check collisions with enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                for (Bullet bullet : bullets) {
                    if (bullet != null && isColliding(enemy, bullet)) {
                        // Handle enemy hit
                        enemy.takeDamage(10);
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     *
     * @param bullets array of active bullets
     * @param map the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is outside map boundaries
                if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                    // Remove bullet (mark as null for simplicity)
                    // In a real implementation, this would involve removing from array
                    // For now, we'll just mark it as inactive
                    bullet = null;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simplified collision detection method.
     *
     * @param entity1 first game entity (tank or bullet)
     * @param entity2 second game entity (tank or bullet)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple distance-based collision detection
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both entities have a radius of 10 for collision detection
        int collisionRadius = 10;
        return distanceSquared <= (collisionRadius * collisionRadius);
    }
}