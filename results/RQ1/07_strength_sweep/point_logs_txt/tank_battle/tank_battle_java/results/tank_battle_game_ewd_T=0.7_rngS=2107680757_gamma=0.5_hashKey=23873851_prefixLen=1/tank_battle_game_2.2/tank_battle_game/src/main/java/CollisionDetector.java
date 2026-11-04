/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank (player or enemies).
     * 
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and player tank
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is near player tank
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                int playerX = player.getX();
                int playerY = player.getY();
                
                // Simple distance-based collision check
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assuming collision radius of 20 units
                if (distanceSquared < 400) { // 20*20 = 400
                    // Handle collision with player
                    player.setHealth(player.getHealth() - 10);
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                for (Bullet bullet : bullets) {
                    if (bullet != null) {
                        // Check if bullet is near enemy tank
                        int bulletX = bullet.getX();
                        int bulletY = bullet.getY();
                        int enemyX = enemy.getX();
                        int enemyY = enemy.getY();
                        
                        // Simple distance-based collision check
                        int dx = bulletX - enemyX;
                        int dy = bulletY - enemyY;
                        int distanceSquared = dx * dx + dy * dy;
                        
                        // Assuming collision radius of 20 units
                        if (distanceSquared < 400) { // 20*20 = 400
                            // Handle collision with enemy
                            enemy.setHealth(enemy.getHealth() - 10);
                        }
                    }
                }
            }
        }
    }
}