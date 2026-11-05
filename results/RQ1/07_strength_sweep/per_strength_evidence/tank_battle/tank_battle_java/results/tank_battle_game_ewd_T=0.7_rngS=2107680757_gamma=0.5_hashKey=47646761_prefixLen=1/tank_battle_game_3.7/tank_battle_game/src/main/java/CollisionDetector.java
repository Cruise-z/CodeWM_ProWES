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
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.health -= 10;
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.health -= 10;
            }
        }
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position matches tank position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
    
    /**
     * Checks if a tank has collided with map boundaries.
     * 
     * @param tank The tank to check
     * @param map The map to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if tank is outside boundaries
        if (tank.getX() < boundaries.x || 
            tank.getX() > boundaries.x + boundaries.width ||
            tank.getY() < boundaries.y || 
            tank.getY() > boundaries.y + boundaries.height) {
            // Handle boundary collision - reduce tank health
            tank.health -= 5;
        }
    }
}