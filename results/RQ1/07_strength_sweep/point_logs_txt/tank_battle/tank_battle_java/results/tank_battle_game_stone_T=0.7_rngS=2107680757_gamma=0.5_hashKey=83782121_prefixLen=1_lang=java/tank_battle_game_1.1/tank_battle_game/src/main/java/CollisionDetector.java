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
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    // Handle collision (e.g., reduce health, remove bullet)
                    enemy.health -= 10;
                    // In a real implementation, we might want to remove the bullet here
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision (e.g., reduce health, remove bullet)
                player.health -= 10;
                // In a real implementation, we might want to remove the bullet here
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank The tank to check
     * @param boundaries The map boundaries
     */
    public void checkBoundaryCollision(Tank tank, java.awt.Rectangle boundaries) {
        // Get tank position and dimensions
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 40; // Assuming tank width is 40
        int tankHeight = 40; // Assuming tank height is 40
        
        // Check if tank is outside boundaries
        if (tankX < boundaries.x || 
            tankY < boundaries.y || 
            tankX + tankWidth > boundaries.x + boundaries.width || 
            tankY + tankHeight > boundaries.y + boundaries.height) {
            // Handle boundary collision (e.g., stop movement, change direction)
            // For simplicity, we'll just reduce health
            tank.health -= 5;
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * 
     * @param entity1 First entity (bullet or tank)
     * @param entity2 Second entity (bullet or tank)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Get bullet position and dimensions
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        // Get tank position and dimensions
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 40; // Assuming tank width is 40
        int tankHeight = 40; // Assuming tank height is 40
        
        // Simple rectangle intersection check
        return bulletX < tankX + tankWidth &&
               bulletX + bulletWidth > tankX &&
               bulletY < tankY + tankHeight &&
               bulletY + bulletHeight > tankY;
    }
}