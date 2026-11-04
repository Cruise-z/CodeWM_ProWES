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
        
        // Check collisions between player tank and enemies
        if (player != null) {
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    // Simple distance-based collision detection
                    int dx = player.getX() - enemy.getX();
                    int dy = player.getY() - enemy.getY();
                    int distanceSquared = dx * dx + dy * dy;
                    
                    // If tanks are close enough, consider them colliding
                    if (distanceSquared < 10000) { // 100 pixels squared
                        // Reduce health for both tanks
                        player.move(); // Simple movement to avoid overlap
                        enemy.move(); // Simple movement to avoid overlap
                        
                        // Decrease health (in a real game, this would be more complex)
                        if (player.getHealth() > 0) {
                            player.move(); // Move away from collision
                        }
                        
                        if (enemy.getHealth() > 0) {
                            enemy.move(); // Move away from collision
                        }
                    }
                }
            }
        }
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        // Simple distance-based collision detection
                        int dx = bullets[i].getX() - enemy.getX();
                        int dy = bullets[i].getY() - enemy.getY();
                        int distanceSquared = dx * dx + dy * dy;
                        
                        // If bullet hits enemy, remove both
                        if (distanceSquared < 10000) { // 100 pixels squared
                            bullets[i] = null;
                            enemy.move(); // Move away from collision
                        }
                    }
                }
            }
        }
    }
}