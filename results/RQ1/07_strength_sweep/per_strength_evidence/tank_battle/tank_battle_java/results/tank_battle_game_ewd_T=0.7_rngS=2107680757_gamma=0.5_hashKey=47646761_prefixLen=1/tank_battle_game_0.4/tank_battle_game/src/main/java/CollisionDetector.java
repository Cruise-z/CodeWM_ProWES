/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and removes
     * bullets that go out of bounds.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(25); // Apply damage to player
                    // Remove the bullet after collision
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(25); // Apply damage to enemy
                        // Remove the bullet after collision
                        bullets[i] = null;
                        break; // Break inner loop since bullet is destroyed
                    }
                }
            }
        }
        
        // Remove bullets that are out of bounds or have been destroyed
        removeOutOfBoundsBullets(bullets, map);
    }
    
    /**
     * Checks if two rectangular objects are colliding.
     * 
     * @param bullet the bullet object
     * @param tank the tank object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 30;  // Assuming tank width
        int tankHeight = 30; // Assuming tank height
        
        // Simple axis-aligned bounding box collision detection
        return bulletX < tankX + tankWidth &&
               bulletX + bulletWidth > tankX &&
               bulletY < tankY + tankHeight &&
               bulletY + bulletHeight > tankY;
    }
    
    /**
     * Removes bullets that are out of map bounds.
     * 
     * @param bullets array of bullets to check
     * @param map the game map
     */
    private void removeOutOfBoundsBullets(Bullet[] bullets, Map map) {
        // Note: This is a simplified implementation that doesn't actually
        // modify the bullets array. In a real implementation, you might want
        // to use a more sophisticated data structure like ArrayList for dynamic
        // removal of elements.
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !bullet.isWithinBounds(map)) {
                bullets[i] = null; // Mark for removal
            }
        }
    }
}