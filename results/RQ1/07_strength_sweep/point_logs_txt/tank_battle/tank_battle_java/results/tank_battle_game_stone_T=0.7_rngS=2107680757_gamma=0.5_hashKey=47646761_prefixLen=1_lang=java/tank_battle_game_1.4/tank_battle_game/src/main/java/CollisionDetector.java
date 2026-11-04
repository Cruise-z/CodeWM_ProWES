/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when bullets hit tanks or when
 * tanks hit map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Check against each enemy tank
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                // Simple collision detection - check if bullet position matches enemy position
                if (bullet.getX() == enemy.getX() && bullet.getY() == enemy.getY()) {
                    // Reduce enemy health when hit
                    enemy.health -= 25;
                }
            }
            
            // Check against player tank
            if (player != null && bullet.getX() == player.getX() && bullet.getY() == player.getY()) {
                // Reduce player health when hit
                player.health -= 25;
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map containing boundaries
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check each tank for boundary collisions
        for (Tank tank : tanks) {
            if (tank == null) continue;
            
            // Check if tank is outside of boundaries
            if (!boundaries.contains(tank.getX(), tank.getY())) {
                // Simple boundary handling - reset tank to within bounds
                tank.x = Math.max(0, Math.min(boundaries.width - 1, tank.x));
                tank.y = Math.max(0, Math.min(boundaries.height - 1, tank.y));
            }
        }
    }
}