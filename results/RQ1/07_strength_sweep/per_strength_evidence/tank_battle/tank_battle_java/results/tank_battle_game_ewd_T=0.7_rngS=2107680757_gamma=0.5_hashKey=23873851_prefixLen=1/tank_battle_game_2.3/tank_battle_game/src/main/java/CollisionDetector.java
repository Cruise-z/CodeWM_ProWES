/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly by removing collided bullets and reducing tank health.
     *
     * @param game the current game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of map bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet from array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null) {
                int playerX = player.getX();
                int playerY = player.getY();
                
                // Simple distance-based collision detection
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume collision radius of 20 units for simplicity
                if (distanceSquared < 400) { // 20^2
                    // Reduce player health
                    int currentHealth = player.getHealth();
                    player.setHealth(currentHealth - 10);
                    
                    // Remove bullet from array
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Simple distance-based collision detection
                int dx = bulletX - enemyX;
                int dy = bulletY - enemyY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume collision radius of 20 units for simplicity
                if (distanceSquared < 400) { // 20^2
                    // Reduce enemy health
                    int currentHealth = enemy.getHealth();
                    enemy.setHealth(currentHealth - 10);
                    
                    // Remove bullet from array
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
}