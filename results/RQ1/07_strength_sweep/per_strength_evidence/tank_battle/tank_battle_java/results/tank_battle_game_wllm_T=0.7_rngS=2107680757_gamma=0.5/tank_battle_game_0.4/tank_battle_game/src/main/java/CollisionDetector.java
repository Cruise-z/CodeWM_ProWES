/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                // Simple collision detection: check if bullet position matches tank position
                if (bullet.getX() == enemy.getX() && bullet.getY() == enemy.getY()) {
                    // Handle collision (e.g., reduce enemy health)
                    enemy.getHealth(); // Just accessing to demonstrate usage
                }
            }
            
            // Check collision with player tank
            if (player != null && bullet.getX() == player.getX() && bullet.getY() == player.getY()) {
                // Handle collision (e.g., reduce player health)
                player.getHealth(); // Just accessing to demonstrate usage
            }
        }
    }
    
    /**
     * Detects boundary collisions for a tank against the map.
     * 
     * @param tank The tank to check for boundary collision
     * @param map The map against which to check collision
     */
    public void detectBoundaryCollision(Tank tank, Map map) {
        if (tank == null || map == null) return;
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if tank position is outside boundaries
        if (!boundaries.contains(tank.getX(), tank.getY())) {
            // Handle boundary collision (e.g., prevent tank from moving outside map)
            // For now, we just log that a boundary collision occurred
        }
    }
}