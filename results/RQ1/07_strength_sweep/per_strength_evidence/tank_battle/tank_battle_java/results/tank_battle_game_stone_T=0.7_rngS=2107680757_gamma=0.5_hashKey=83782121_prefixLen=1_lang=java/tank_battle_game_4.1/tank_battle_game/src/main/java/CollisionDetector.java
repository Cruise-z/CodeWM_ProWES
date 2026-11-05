/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, updating the game state accordingly.
     * 
     * @param game The current game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10); // Reduce player health
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        // Assuming tank size is 30x30 pixels and bullet size is 5x5 pixels
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet's position is within tank's bounds
        return (bulletX >= tankX && bulletX <= tankX + 30 &&
                bulletY >= tankY && bulletY <= tankY + 30);
    }
}