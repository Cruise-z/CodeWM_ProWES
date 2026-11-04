/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check bullet collisions with map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check if bullet is out of bounds
                if (!mapBounds.contains(bullets[i].getX(), bullets[i].getY())) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                }
            }
        }
        
        // Check player collisions with enemies
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                // Simple distance-based collision check
                int dx = player.getX() - enemy.getX();
                int dy = player.getY() - enemy.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // If collision detected, reduce player health
                if (distanceSquared < 100) { // Threshold for collision
                    player.setHealth(player.getHealth() - 1);
                }
            }
        }
        
        // Check bullet collisions with tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player
                if (player != null && player.getHealth() > 0) {
                    int dx = bullets[i].getX() - player.getX();
                    int dy = bullets[i].getY() - player.getY();
                    int distanceSquared = dx * dx + dy * dy;
                    
                    if (distanceSquared < 100) { // Threshold for collision
                        player.setHealth(player.getHealth() - 1);
                        bullets[i] = null; // Remove bullet
                    }
                }
                
                // Check collision with enemies
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        int dx = bullets[i].getX() - enemy.getX();
                        int dy = bullets[i].getY() - enemy.getY();
                        int distanceSquared = dx * dx + dy * dy;
                        
                        if (distanceSquared < 100) { // Threshold for collision
                            enemy.setHealth(enemy.getHealth() - 1);
                            bullets[i] = null; // Remove bullet
                            break; // Break inner loop since bullet is destroyed
                        }
                    }
                }
            }
        }
    }
}