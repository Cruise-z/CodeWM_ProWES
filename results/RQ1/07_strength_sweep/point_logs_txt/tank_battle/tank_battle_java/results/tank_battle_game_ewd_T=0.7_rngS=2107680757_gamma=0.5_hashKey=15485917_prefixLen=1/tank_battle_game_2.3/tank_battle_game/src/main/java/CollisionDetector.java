/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule for detecting collisions between tanks and bullets.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks in the game.
     * Updates the health of affected tanks and removes collided bullets.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (both player and enemies)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is still within map boundaries
            if (!map.isBulletWithinBoundaries(bullet)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(10);
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(10);
                        bullets[i] = null;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * Simple distance-based collision detection.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on proximity
        // In a more advanced implementation, this could use bounding boxes or circles
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Calculate squared distance to avoid expensive square root operation
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Collision threshold (can be adjusted)
        int collisionThreshold = 25; // Adjust as needed
        
        return distanceSquared <= collisionThreshold;
    }
}