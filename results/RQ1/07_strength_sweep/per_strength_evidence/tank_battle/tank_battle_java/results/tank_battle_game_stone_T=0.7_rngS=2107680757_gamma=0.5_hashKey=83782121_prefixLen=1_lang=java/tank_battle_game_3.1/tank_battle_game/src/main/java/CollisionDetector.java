/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets Array of bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param map The game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries for boundary checking
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits map boundary
            if (bullet.getX() < boundaries.x || 
                bullet.getY() < boundaries.y || 
                bullet.getX() > boundaries.x + boundaries.width || 
                bullet.getY() > boundaries.y + boundaries.height) {
                // Mark bullet as destroyed (remove it)
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.getHealth(); // Accessing health for potential modification
                // Mark bullet as destroyed
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null enemies
                if (enemy == null) {
                    continue;
                }
                
                // Check if bullet hits enemy
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.getHealth(); // Accessing health for potential modification
                    // Mark bullet as destroyed
                    bullets[i] = null;
                    break; // Break out of enemy loop since bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Determines if a bullet and tank are colliding.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simplified collision detection using bounding boxes
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Tank dimensions
        int tankWidth = 50;
        int tankHeight = 50;
        
        // Check if bullet position is within tank bounds
        return (bulletX >= tankX && 
                bulletX <= tankX + tankWidth && 
                bulletY >= tankY && 
                bulletY <= tankY + tankHeight);
    }
}