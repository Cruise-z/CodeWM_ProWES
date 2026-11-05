/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player The player's tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of active bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for player bullet
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits map boundary
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet (mark as null in array)
                // Note: Actual removal would require array manipulation
                continue;
            }
            
            // Check collision with enemies
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                // Simple distance-based collision check
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // Assume collision radius of 20 units
                if (distance < 20) {
                    // Reduce enemy health
                    enemy.health -= 10;
                }
            }
            
            // Check collision with player (if enemy bullet)
            if (player != null) {
                int dx = bullet.getX() - player.getX();
                int dy = bullet.getY() - player.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // Assume collision radius of 20 units
                if (distance < 20) {
                    // Reduce player health
                    player.health -= 10;
                }
            }
        }
        
        // Check collisions for player tank with enemies
        if (player != null) {
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                int dx = player.getX() - enemy.getX();
                int dy = player.getY() - enemy.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // Assume collision radius of 20 units
                if (distance < 20) {
                    // Both tanks take damage
                    player.health -= 5;
                    enemy.health -= 5;
                }
            }
        }
    }
}