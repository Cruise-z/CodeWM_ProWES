/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of map bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                int playerX = player.getX();
                int playerY = player.getY();
                
                // Simple distance-based collision detection
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume tank radius is 20 for collision detection
                int tankRadius = 20;
                if (distanceSquared <= tankRadius * tankRadius) {
                    // Player hit
                    player.takeDamage(25); // Deal damage to player
                    bullets[i] = null; // Remove bullet
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null enemies
                if (enemy == null || !enemy.isAlive()) {
                    continue;
                }
                
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Simple distance-based collision detection
                int dx = bulletX - enemyX;
                int dy = bulletY - enemyY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume tank radius is 20 for collision detection
                int tankRadius = 20;
                if (distanceSquared <= tankRadius * tankRadius) {
                    // Enemy hit
                    enemy.takeDamage(25); // Deal damage to enemy
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
    }
}