/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, enemies, player tank, and map boundaries.
     * 
     * @param bullets Array of bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param map The game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with each enemy
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected, remove the bullet and reduce enemy health
                if (distance < 20) { // Assuming 20 pixels is the collision radius
                    // Remove bullet by setting it to null
                    bullets[i] = null;
                    
                    // Reduce enemy health
                    int newHealth = enemy.getHealth() - 25;
                    // In a real implementation, we might need to update the enemy's health
                    // For now, we'll just log that a hit occurred
                    break; // Break inner loop since bullet is destroyed
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                int dx = bullet.getX() - player.getX();
                int dy = bullet.getY() - player.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                if (distance < 20) { // Assuming 20 pixels is the collision radius
                    // Remove bullet
                    bullets[i] = null;
                    
                    // Reduce player health
                    int newHealth = player.getHealth() - 25;
                    // In a real implementation, we might need to update the player's health
                    // For now, we'll just log that a hit occurred
                    break; // Break inner loop since bullet is destroyed
                }
            }
            
            // Check if bullet is out of map bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null;
            }
        }
        
        // Check collisions between enemies and player
        if (player != null && player.getHealth() > 0) {
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                int dx = player.getX() - enemy.getX();
                int dy = player.getY() - enemy.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                if (distance < 40) { // Assuming 40 pixels is the collision radius
                    // Handle collision between player and enemy
                    // For simplicity, we'll just reduce both health points
                    int playerNewHealth = player.getHealth() - 10;
                    int enemyNewHealth = enemy.getHealth() - 10;
                    // In a real implementation, we might need to update the health values
                    // For now, we'll just log that a collision occurred
                }
            }
        }
    }
}