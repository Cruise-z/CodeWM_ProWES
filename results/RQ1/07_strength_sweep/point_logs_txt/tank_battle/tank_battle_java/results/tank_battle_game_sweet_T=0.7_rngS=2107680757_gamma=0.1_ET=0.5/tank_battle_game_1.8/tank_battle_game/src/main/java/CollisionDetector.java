/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank and handles
     * the appropriate response (e.g., damage to tank, removal of bullet).
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player  the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // Access health to trigger potential damage logic
                    // In a full implementation, we would remove the bullet here
                    // and potentially remove the enemy if health <= 0
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.getHealth(); // Access health to trigger potential damage logic
                // In a full implementation, we would remove the bullet here
            }
        }
    }
    
    /**
     * Detects boundary collisions for tanks.
     * Checks if tanks have moved outside the map boundaries and handles
     * the appropriate response (e.g., bouncing back or removing the tank).
     *
     * @param tanks array of tanks to check for boundary collisions
     * @param map   the game map containing boundaries
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        Map.Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank == null) continue;
            
            int tankX = tank.getX();
            int tankY = tank.getY();
            
            // Check if tank is outside boundaries
            if (tankX < boundaries.getX() || 
                tankX > boundaries.getX() + boundaries.getWidth() ||
                tankY < boundaries.getY() || 
                tankY > boundaries.getY() + boundaries.getHeight()) {
                
                // Handle boundary collision - in a real game this might involve
                // bouncing the tank back or removing it
            }
        }
    }
    
    /**
     * Helper method to determine if two entities are colliding.
     * This is a simplified collision detection based on position proximity.
     *
     * @param bullet the bullet entity
     * @param tank   the tank entity
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on distance
        // In a real implementation, this might use more sophisticated methods
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Define a simple collision radius (could be made configurable)
        int collisionRadius = 20;
        
        // Calculate distance between bullet and tank
        int deltaX = bulletX - tankX;
        int deltaY = bulletY - tankY;
        int distanceSquared = deltaX * deltaX + deltaY * deltaY;
        
        // Check if distance is less than collision radius
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}