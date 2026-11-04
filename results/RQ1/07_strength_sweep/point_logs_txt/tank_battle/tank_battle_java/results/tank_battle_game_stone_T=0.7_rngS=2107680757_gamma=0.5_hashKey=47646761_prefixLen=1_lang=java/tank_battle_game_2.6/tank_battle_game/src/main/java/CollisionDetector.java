/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-enemy collisions
        checkPlayerEnemyCollisions(player, enemies, map);
        
        // Check bullet-enemy collisions
        checkBulletEnemyCollisions(bullets, enemies, map);
        
        // Check bullet-player collisions
        checkBulletPlayerCollisions(bullets, player, map);
        
        // Check bullet-map boundary collisions
        checkBulletMapBoundaryCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between player and enemy tanks.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param map The game map
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies, Map map) {
        // For simplicity, assume collision detection based on position overlap
        // In a real implementation, this might use more sophisticated collision detection
        for (Tank enemy : enemies) {
            if (enemy != null && isColliding(player, enemy)) {
                // Handle collision - reduce health or other game logic
                player.destroy();
                enemy.destroy();
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and enemy tanks.
     * 
     * @param bullets Array of bullets
     * @param enemies Array of enemy tanks
     * @param map The game map
     */
    private void checkBulletEnemyCollisions(Bullet[] bullets, Tank[] enemies, Map map) {
        for (Bullet bullet : bullets) {
            if (bullet != null && !bullet.isDestroyed()) {
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        // Handle collision - destroy bullet and enemy
                        bullet.destroy();
                        enemy.destroy();
                        break; // Break after first hit to avoid multiple hits
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and the player tank.
     * 
     * @param bullets Array of bullets
     * @param player The player tank
     * @param map The game map
     */
    private void checkBulletPlayerCollisions(Bullet[] bullets, Tank player, Map map) {
        for (Bullet bullet : bullets) {
            if (bullet != null && !bullet.isDestroyed()) {
                if (isColliding(bullet, player)) {
                    // Handle collision - destroy bullet and player
                    bullet.destroy();
                    player.destroy();
                    break; // Break after first hit
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     * 
     * @param bullets Array of bullets
     * @param map The game map
     */
    private void checkBulletMapBoundaryCollisions(Bullet[] bullets, Map map) {
        for (Bullet bullet : bullets) {
            if (bullet != null && !bullet.isDestroyed()) {
                // Check if bullet is outside map boundaries
                if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                    bullet.destroy();
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // In a real implementation, this could use more advanced algorithms
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
}