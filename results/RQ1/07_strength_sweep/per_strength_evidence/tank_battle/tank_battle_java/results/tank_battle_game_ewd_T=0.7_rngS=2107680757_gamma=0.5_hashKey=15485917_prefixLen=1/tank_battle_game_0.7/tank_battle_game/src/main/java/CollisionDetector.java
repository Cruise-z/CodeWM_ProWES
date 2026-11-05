/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank (player or enemies).
     * 
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        // Handle collision - reduce enemy health
                        enemy.getHealth(); // This would typically reduce health
                    }
                }
                
                // Check collision with player tank
                if (player != null && isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // This would typically reduce health
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check for boundary collision
     * @param map the map to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if tank is outside boundaries
        if (!boundaries.contains(tankX, tankY)) {
            // Handle boundary collision - could involve tank movement correction
            // or damage to tank
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * This is a simple point-based collision detection.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return false;
        }
        
        // Simple collision detection: check if bullet and tank occupy the same position
        return (bullet.getX() == tank.getX() && bullet.getY() == tank.getY());
    }
}