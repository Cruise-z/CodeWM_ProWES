/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the Game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks/enemies
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && !player.isDestroyed()) {
                if (isColliding(bullet, player)) {
                    player.setHealth(player.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(bullets, bullet);
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && !enemy.isDestroyed()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.setHealth(enemy.getHealth() - 10);
                        // Remove the bullet after collision
                        removeBullet(bullets, bullet);
                        break;
                    }
                }
            }
            
            // Check if bullet is out of bounds
            if (!map.isBulletWithinBoundaries(bullet)) {
                removeBullet(bullets, bullet);
            }
        }
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * Simple bounding box collision detection.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletSize = bullet.getSize();
        
        // Simple bounding box collision detection
        return (bulletX < tankX + 20 && 
                bulletX + bulletSize > tankX &&
                bulletY < tankY + 20 && 
                bulletY + bulletSize > tankY);
    }
    
    /**
     * Removes a bullet from the bullets array.
     *
     * @param bullets the array of bullets
     * @param bullet the bullet to remove
     */
    private void removeBullet(Bullet[] bullets, Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}