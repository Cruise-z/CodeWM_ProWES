/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, updating game state accordingly.
     * 
     * @param game The game instance containing all entities to check for collisions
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
            if (player != null && isColliding(player, bullet)) {
                player.takeDamage(10); // Reduce player health
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.takeDamage(10); // Reduce enemy health
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param tank The tank entity to check
     * @param bullet The bullet entity to check
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple distance-based collision detection
        int dx = tank.getX() - bullet.getX();
        int dy = tank.getY() - bullet.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Assume tank radius is 15 and bullet radius is 5 for collision detection
        return distance < 20; // 15 + 5 = 20 pixels threshold
    }
}