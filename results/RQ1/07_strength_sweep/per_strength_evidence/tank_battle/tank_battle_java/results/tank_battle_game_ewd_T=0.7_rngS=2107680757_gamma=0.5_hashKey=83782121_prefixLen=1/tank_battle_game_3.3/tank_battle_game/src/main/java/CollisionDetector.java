/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the pure rule logic for detecting when entities collide.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Remove bullets that go out of bounds
                if (bullets[i].getY() < 0 || 
                    bullets[i].getX() < 0 || 
                    bullets[i].getX() > mapBounds.width ||
                    bullets[i].getY() > mapBounds.height) {
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between player and enemies
        if (player != null) {
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    // Simple distance-based collision check
                    int dx = player.getX() - enemy.getX();
                    int dy = player.getY() - enemy.getY();
                    int distanceSquared = dx * dx + dy * dy;
                    
                    // If tanks are close enough, consider them colliding
                    if (distanceSquared < 10000) { // 100px radius squared
                        // Reduce health for both tanks
                        player.move(); // Simple movement to simulate collision
                        enemy.move(); // Simple movement to simulate collision
                    }
                }
            }
        }
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        // Simple distance-based collision check
                        int dx = bullets[i].getX() - enemy.getX();
                        int dy = bullets[i].getY() - enemy.getY();
                        int distanceSquared = dx * dx + dy * dy;
                        
                        // If bullet hits enemy
                        if (distanceSquared < 10000) { // 100px radius squared
                            enemy.move(); // Move enemy to simulate hit
                            bullets[i] = null; // Remove bullet
                            break; // Break inner loop since bullet is destroyed
                        }
                    }
                }
            }
        }
    }
}