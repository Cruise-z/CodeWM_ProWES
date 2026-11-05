/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the health of tanks and removes hit bullets.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected (bullet hits enemy)
                if (distance < 20) { // Assuming 20 is the collision radius
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove the bullet
                    bullets[i] = null;
                    
                    // Break inner loop since bullet is destroyed
                    break;
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                int dx = bullet.getX() - player.getX();
                int dy = bullet.getY() - player.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected (bullet hits player)
                if (distance < 20) { // Assuming 20 is the collision radius
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove the bullet
                    bullets[i] = null;
                }
            }
            
            // Check if bullet is out of bounds
            if (bullet != null && !map.isInBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null;
            }
        }
    }
}