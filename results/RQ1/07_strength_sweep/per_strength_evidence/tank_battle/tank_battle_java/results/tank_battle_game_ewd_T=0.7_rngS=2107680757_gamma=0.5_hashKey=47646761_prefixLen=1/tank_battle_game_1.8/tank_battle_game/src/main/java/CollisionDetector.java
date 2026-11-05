/**
 * CollisionDetector class handles collision detection between game entities.
 * It provides methods to detect collisions between bullets and tanks,
 * as well as collisions between tanks and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                // Simple collision detection: check if bullet and tank are at the same position
                if (bullet.getX() == enemy.getX() && bullet.getY() == enemy.getY()) {
                    // Handle enemy hit
                    enemy.getHealth(); // This would typically reduce enemy health
                }
            }
            
            // Check collisions between bullets and player tank
            if (bullet.getX() == player.getX() && bullet.getY() == player.getY()) {
                // Handle player hit
                player.getHealth(); // This would typically reduce player health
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
        Rectangle boundaries = map.getBoundaries();
        
        // Check each tank for boundary collisions
        for (Tank tank : tanks) {
            if (tank == null) continue;
            
            int tankX = tank.getX();
            int tankY = tank.getY();
            
            // Check if tank is outside map boundaries
            if (tankX < boundaries.x || tankX > boundaries.x + boundaries.width ||
                tankY < boundaries.y || tankY > boundaries.y + boundaries.height) {
                // Handle boundary collision
                // In a real implementation, this might involve:
                // - Reverting tank position
                // - Removing tank from game
                // - Playing sound effect
            }
        }
    }
}