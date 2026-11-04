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
     * @param player Player tank
     * @param map Game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check bullet collisions with map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check if bullet is out of map bounds
                if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                    // Remove bullet from array (mark as null)
                    bullets[i] = null;
                }
            }
        }
        
        // Check bullet collisions with enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        // Simple collision check (bounding box)
                        if (Math.abs(bullet.getX() - enemy.getX()) < 20 && 
                            Math.abs(bullet.getY() - enemy.getY()) < 20) {
                            // Reduce enemy health
                            enemy.health -= 25;
                            
                            // Remove bullet from array (mark as null)
                            bullets[i] = null;
                            
                            // Break inner loop since bullet hit something
                            break;
                        }
                    }
                }
            }
        }
        
        // Check bullet collisions with player tank
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                if (player != null && player.getHealth() > 0) {
                    // Simple collision check (bounding box)
                    if (Math.abs(bullet.getX() - player.getX()) < 20 && 
                        Math.abs(bullet.getY() - player.getY()) < 20) {
                        // Reduce player health
                        player.health -= 25;
                        
                        // Remove bullet from array (mark as null)
                        bullets[i] = null;
                    }
                }
            }
        }
    }
}