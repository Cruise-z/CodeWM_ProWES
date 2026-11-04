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
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // This will be implemented to reduce health
                    // In a real implementation, we might remove the bullet here
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // This will be implemented to reduce health
                    // In a real implementation, we might remove the bullet here
                }
            }
        }
    }
    
    /**
     * Checks boundary collision for a tank against map boundaries.
     * 
     * @param tank Tank to check for boundary collision
     * @param boundaries Rectangle representing map boundaries
     */
    public void checkBoundaryCollision(Tank tank, Rectangle boundaries) {
        if (tank == null) return;
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside boundaries
        if (!boundaries.contains(tankX, tankY)) {
            // Handle boundary collision - could reduce health or prevent movement
            // For now, we'll just log the collision
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * 
     * @param bullet Bullet entity
     * @param tank Tank entity
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) return false;
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple distance-based collision detection
        // In a real implementation, this might be more sophisticated
        int distanceX = Math.abs(bulletX - tankX);
        int distanceY = Math.abs(bulletY - tankY);
        
        // Assuming a simple collision radius for demonstration
        // A real implementation might use more precise collision detection
        return distanceX < 10 && distanceY < 10;
    }
}