/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, and updates the game state accordingly.
     * 
     * @param game The game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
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
            if (isColliding(player, bullet)) {
                player.takeDamage(10); // Reduce player health
                // Remove bullet from active bullets
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(10); // Reduce enemy health
                    // Remove bullet from active bullets
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection based on distance
        // In a real game, this could be more sophisticated (bounding box, pixel-perfect, etc.)
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Calculate distance between tank and bullet
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // If distance is less than a threshold, consider it a collision
        // Using a simple threshold for demonstration
        return distance < 20;
    }
}