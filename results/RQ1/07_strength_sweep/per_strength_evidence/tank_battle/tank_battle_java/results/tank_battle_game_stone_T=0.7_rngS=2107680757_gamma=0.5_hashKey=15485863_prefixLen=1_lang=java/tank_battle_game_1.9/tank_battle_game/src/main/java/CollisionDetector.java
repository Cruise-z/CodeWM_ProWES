/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as tanks and map boundaries.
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
                    enemy.getHealth(); // Just accessing to demonstrate usage
                    // In a real implementation, we would reduce enemy health here
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // Just accessing to demonstrate usage
                    // In a real implementation, we would reduce player health here
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank Tank to check for boundary collision
     * @param boundaries Rectangle representing map boundaries
     */
    public void checkBoundaryCollision(Tank tank, java.awt.Rectangle boundaries) {
        if (tank == null) return;
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Check if tank is outside map boundaries
        if (tankX < boundaries.x || 
            tankY < boundaries.y || 
            tankX + tankWidth > boundaries.x + boundaries.width || 
            tankY + tankHeight > boundaries.y + boundaries.height) {
            
            // Handle boundary collision - could adjust tank position or damage tank
            // In a real implementation, we might adjust position or reduce health
        }
    }
    
    /**
     * Determines if two game objects are colliding.
     * 
     * @param obj1 First game object
     * @param obj2 Second game object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameEntity obj1, GameEntity obj2) {
        if (obj1 == null || obj2 == null) {
            return false;
        }
        
        return obj1.getX() < obj2.getX() + obj2.getWidth() &&
               obj1.getX() + obj1.getWidth() > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2.getHeight() &&
               obj1.getY() + obj1.getHeight() > obj2.getY();
    }
}