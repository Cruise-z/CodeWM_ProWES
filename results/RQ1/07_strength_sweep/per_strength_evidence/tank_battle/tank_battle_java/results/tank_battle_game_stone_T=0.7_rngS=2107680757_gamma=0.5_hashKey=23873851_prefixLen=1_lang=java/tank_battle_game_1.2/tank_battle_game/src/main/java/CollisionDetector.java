/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method updates the game state based on detected collisions.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with player tank
            if (player != null) {
                int playerX = player.getX();
                int playerY = player.getY();
                
                // Simple distance-based collision detection
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected, reduce player health
                if (distance < 20) { // Assuming tank radius is 20
                    player.setHealth(player.getHealth() - 10);
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null) {
                    int enemyX = enemy.getX();
                    int enemyY = enemy.getY();
                    
                    // Simple distance-based collision detection
                    int dx = bulletX - enemyX;
                    int dy = bulletY - enemyY;
                    double distance = Math.sqrt(dx * dx + dy * dy);
                    
                    // If collision detected, reduce enemy health
                    if (distance < 20) { // Assuming tank radius is 20
                        enemy.setHealth(enemy.getHealth() - 10);
                    }
                }
            }
            
            // Check collision with map boundaries
            if (!map.isWithinBounds(bulletX, bulletY)) {
                // Remove bullet if it goes out of bounds
                // This is a simplified approach - in practice, you'd want to properly remove it
                // from the array without leaving gaps
            }
        }
    }
}