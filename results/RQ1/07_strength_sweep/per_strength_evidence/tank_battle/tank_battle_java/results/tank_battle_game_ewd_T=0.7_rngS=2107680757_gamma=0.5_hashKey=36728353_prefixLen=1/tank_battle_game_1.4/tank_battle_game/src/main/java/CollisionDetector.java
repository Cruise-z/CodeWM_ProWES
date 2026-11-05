/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param player   the player tank
     * @param enemies  array of enemy tanks
     * @param bullets  array of bullets
     * @param map      the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks
        checkBulletTankCollisions(player, enemies, bullets);
        
        // Check collisions between bullets and map boundaries
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Check for collisions between bullets and tanks (both player and enemies).
     *
     * @param player   the player tank
     * @param enemies  array of enemy tanks
     * @param bullets  array of bullets
     */
    private void checkBulletTankCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
        // Check player bullets against enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank (if applicable)
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(bullet, bullets);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(bullet, bullets);
                    break;
                }
            }
        }
    }
    
    /**
     * Check for collisions between bullets and map boundaries.
     *
     * @param bullets array of bullets
     * @param map     the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        Map.Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (bullet.getY() < boundaries.getY() || 
                bullet.getY() > boundaries.getY() + boundaries.getHeight() ||
                bullet.getX() < boundaries.getX() || 
                bullet.getX() > boundaries.getX() + boundaries.getWidth()) {
                // Remove the bullet if it goes out of bounds
                removeBullet(bullet, bullets);
            }
        }
    }
    
    /**
     * Determine if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param tank  the tank entity
     * @param bullet the bullet entity
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple bounding box collision detection
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 40; // Assuming tank width is 40
        int tankHeight = 40; // Assuming tank height is 40
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        return (tankX < bulletX + bulletWidth &&
                tankX + tankWidth > bulletX &&
                tankY < bulletY + bulletHeight &&
                tankY + tankHeight > bulletY);
    }
    
    /**
     * Remove a bullet from the bullet array.
     *
     * @param bullet  the bullet to remove
     * @param bullets the array of bullets
     */
    private void removeBullet(Bullet bullet, Bullet[] bullets) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}