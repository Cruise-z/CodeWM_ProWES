/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for determining when collisions occur.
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
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                player.takeDamage(10);
                enemy.takeDamage(10);
            }
        }
        
        // Check bullet-enemy collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    enemy.takeDamage(20);
                    // Remove bullet from array (simplified approach)
                    removeBulletAtIndex(bullets, i);
                    break; // Break after first hit to avoid multiple hits
                }
            }
        }
        
        // Check bullet-player collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (isColliding(bullet, player)) {
                player.takeDamage(15);
                // Remove bullet from array (simplified approach)
                removeBulletAtIndex(bullets, i);
                break; // Break after first hit
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet from array (simplified approach)
                removeBulletAtIndex(bullets, i);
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
        // Simple circle-based collision detection
        int distanceX = entity1.getX() - entity2.getX();
        int distanceY = entity1.getY() - entity2.getY();
        int distanceSquared = distanceX * distanceX + distanceY * distanceY;
        
        // Assuming both entities have a radius of 20 for collision detection
        int radiusSum = 20 + 20;
        return distanceSquared <= radiusSum * radiusSum;
    }
    
    /**
     * Removes a bullet at the specified index from the bullet array.
     * 
     * @param bullets Array of bullets
     * @param index Index of the bullet to remove
     */
    private void removeBulletAtIndex(Bullet[] bullets, int index) {
        // This is a simplified approach for removing elements
        // In a production environment, a more robust data structure might be needed
        for (int i = index; i < bullets.length - 1; i++) {
            bullets[i] = bullets[i + 1];
        }
        // Set last element to null to avoid dangling reference
        bullets[bullets.length - 1] = null;
    }
}