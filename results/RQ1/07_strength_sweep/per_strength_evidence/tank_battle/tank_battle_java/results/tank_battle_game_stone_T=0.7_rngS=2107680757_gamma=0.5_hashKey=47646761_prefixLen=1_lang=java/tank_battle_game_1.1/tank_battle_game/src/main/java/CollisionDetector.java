/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when bullets hit tanks or when
 * tanks hit map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * This method checks if any bullet has collided with any tank and handles
     * the appropriate response (e.g., reducing tank health).
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.health -= 25; // Assume 25 damage per hit
                    
                    // In a real implementation, we might want to remove the bullet here
                    // For simplicity, we'll let the bullet continue moving
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.health -= 25; // Assume 25 damage per hit
                
                // In a real implementation, we might want to remove the bullet here
                // For simplicity, we'll let the bullet continue moving
            }
        }
    }
    
    /**
     * Checks if a tank has collided with the map boundary.
     * This method verifies whether the tank's position is outside the map boundaries.
     *
     * @param tank the tank to check for boundary collision
     * @param map the game map containing boundary information
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if tank is outside map boundaries
        if (tank.getX() < boundaries.x || 
            tank.getX() > boundaries.width || 
            tank.getY() < boundaries.y || 
            tank.getY() > boundaries.height) {
            
            // Handle boundary collision - reduce tank health
            tank.health -= 10; // Assume 10 damage for boundary collision
        }
    }
    
    /**
     * Helper method to determine if two game entities (bullet and tank) are colliding.
     * This is a simple point-in-rectangle collision check.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is within tank's area
        // Assuming tank occupies a 20x20 area centered on its position
        int tankCenterX = tank.getX();
        int tankCenterY = tank.getY();
        int tankSize = 20;
        
        return (bullet.getX() >= tankCenterX - tankSize/2 && 
                bullet.getX() <= tankCenterX + tankSize/2 &&
                bullet.getY() >= tankCenterY - tankSize/2 && 
                bullet.getY() <= tankCenterY + tankSize/2);
    }
}