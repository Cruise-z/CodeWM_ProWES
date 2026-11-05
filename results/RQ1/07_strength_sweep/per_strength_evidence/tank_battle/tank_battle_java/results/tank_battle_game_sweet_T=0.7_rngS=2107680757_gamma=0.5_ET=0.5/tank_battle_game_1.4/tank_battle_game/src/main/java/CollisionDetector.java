/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (enemies and player)
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                
                // Check collision with player tank
                if (player != null && player.getHealth() > 0) {
                    int playerX = player.getX();
                    int playerY = player.getY();
                    
                    // Simple distance-based collision detection
                    int dx = bulletX - playerX;
                    int dy = bulletY - playerY;
                    double distance = Math.sqrt(dx * dx + dy * dy);
                    
                    // If bullet hits player
                    if (distance < 20) { // Assuming tank radius is 20
                        player.setHealth(player.getHealth() - 10);
                        bullets[i] = null; // Remove bullet
                    }
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && enemies[j].getHealth() > 0) {
                        int enemyX = enemies[j].getX();
                        int enemyY = enemies[j].getY();
                        
                        // Simple distance-based collision detection
                        int dx = bulletX - enemyX;
                        int dy = bulletY - enemyY;
                        double distance = Math.sqrt(dx * dx + dy * dy);
                        
                        // If bullet hits enemy
                        if (distance < 20) { // Assuming tank radius is 20
                            enemies[j].setHealth(enemies[j].getHealth() - 10);
                            bullets[i] = null; // Remove bullet
                            break; // Move to next bullet after hit
                        }
                    }
                }
                
                // Check if bullet goes off-screen
                if (!map.getBoundaries().contains(bulletX, bulletY)) {
                    bullets[i] = null; // Remove bullet
                }
            }
        }
    }
}