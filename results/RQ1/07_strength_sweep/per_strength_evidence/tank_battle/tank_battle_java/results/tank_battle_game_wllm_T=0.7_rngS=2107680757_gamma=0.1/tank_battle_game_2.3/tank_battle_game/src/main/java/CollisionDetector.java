/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player collisions with enemies
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check player collisions with bullets
        checkPlayerBulletCollisions(player, bullets);
        
        // Check enemy collisions with bullets
        checkEnemyBulletCollisions(enemies, bullets);
        
        // Check bullet collisions with map boundaries
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        if (player == null) return;
        
        for (Tank enemy : enemies) {
            if (enemy != null && isColliding(player, enemy)) {
                // Reduce health for both tanks (simple collision response)
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
    }
    
    /**
     * Checks for collisions between the player tank and bullets.
     * 
     * @param player the player tank
     * @param bullets array of bullets
     */
    private void checkPlayerBulletCollisions(Tank player, Bullet[] bullets) {
        if (player == null) return;
        
        for (Bullet bullet : bullets) {
            if (bullet != null && isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 5);
                // Remove the bullet after collision
                removeBullet(bullet, bullets);
            }
        }
    }
    
    /**
     * Checks for collisions between enemy tanks and bullets.
     * 
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     */
    private void checkEnemyBulletCollisions(Tank[] enemies, Bullet[] bullets) {
        for (Tank enemy : enemies) {
            if (enemy == null) continue;
            
            for (Bullet bullet : bullets) {
                if (bullet != null && isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 15);
                    // Remove the bullet after collision
                    removeBullet(bullet, bullets);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     * 
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        if (map == null) return;
        
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet != null && 
                (bullet.getX() < 0 || bullet.getX() > boundaries.width ||
                 bullet.getY() < 0 || bullet.getY() > boundaries.height)) {
                // Remove bullet if it goes out of bounds
                removeBullet(bullet, bullets);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        if (entity1 == null || entity2 == null) return false;
        
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities are squares with side length 20
        int size = 20;
        
        return (x1 < x2 + size && x1 + size > x2 && 
                y1 < y2 + size && y1 + size > y2);
    }
    
    /**
     * Removes a bullet from the bullets array.
     * 
     * @param bullet the bullet to remove
     * @param bullets array of bullets
     */
    private void removeBullet(Bullet bullet, Bullet[] bullets) {
        if (bullet == null || bullets == null) return;
        
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}