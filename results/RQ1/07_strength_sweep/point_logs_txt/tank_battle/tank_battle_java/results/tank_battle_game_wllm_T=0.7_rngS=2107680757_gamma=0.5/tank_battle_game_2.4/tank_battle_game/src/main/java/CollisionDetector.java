/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method updates the game state based on detected collisions.
     * 
     * @param game The game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (enemies and player)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits any enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.getHealth() > 0) {
                    // Simple collision detection: if bullet and tank are at same position
                    if (bullet.getX() == enemy.getX() && bullet.getY() == enemy.getY()) {
                        // Reduce enemy health
                        enemy.health -= 25;
                        
                        // Remove bullet from the game
                        bullets[i] = null;
                        break;
                    }
                }
            }
            
            // Check if bullet hits player tank
            if (player != null && player.getHealth() > 0) {
                // Simple collision detection: if bullet and player are at same position
                if (bullet.getX() == player.getX() && bullet.getY() == player.getY()) {
                    // Reduce player health
                    player.health -= 25;
                    
                    // Remove bullet from the game
                    bullets[i] = null;
                }
            }
            
            // Check if bullet goes out of map boundaries
            if (!map.isBulletInBounds(bullet)) {
                // Remove bullet from the game
                bullets[i] = null;
            }
        }
        
        // Remove null entries from bullets array
        Bullet[] newBullets = new Bullet[bullets.length];
        int newIndex = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                newBullets[newIndex++] = bullet;
            }
        }
        
        // Copy back to game bullets array
        if (newIndex < bullets.length) {
            System.arraycopy(newBullets, 0, bullets, 0, newIndex);
            // Fill remaining slots with null
            for (int i = newIndex; i < bullets.length; i++) {
                bullets[i] = null;
            }
        }
    }
}