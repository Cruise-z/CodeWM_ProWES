/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates tank health when hit and removes bullets that have collided.
     * 
     * @param game the current game state containing tanks and bullets
     */
    public void detectCollisions(Game game) {
        // Get game components
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove bullet (mark as null)
                    bullets[i] = null;
                    
                    // Break inner loop since bullet is destroyed
                    break;
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet (mark as null)
                bullets[i] = null;
            }
        }
        
        // Remove null bullets from array
        removeNullBullets(bullets);
    }
    
    /**
     * Checks if two game objects are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on distance
        int dx = bullet.getX() - tank.getX();
        int dy = bullet.getY() - tank.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume collision if distance is less than 25 (radius squared)
        return distanceSquared < 25;
    }
    
    /**
     * Removes null bullets from the array by compacting it.
     * 
     * @param bullets the array of bullets to clean
     */
    private void removeNullBullets(Bullet[] bullets) {
        int writeIndex = 0;
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[writeIndex++] = bullets[i];
            }
        }
        
        // Set remaining positions to null
        for (int i = writeIndex; i < bullets.length; i++) {
            bullets[i] = null;
        }
    }
}