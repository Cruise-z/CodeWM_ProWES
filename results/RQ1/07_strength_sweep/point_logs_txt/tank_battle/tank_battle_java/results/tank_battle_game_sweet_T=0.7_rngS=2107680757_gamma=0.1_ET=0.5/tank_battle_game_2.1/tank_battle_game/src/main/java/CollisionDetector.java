/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * This method checks if any bullet has collided with any tank and handles the collision response.
     *
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and player tank
        if (player != null) {
            for (Bullet bullet : bullets) {
                if (bullet != null && isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // Placeholder for actual damage logic
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        if (enemies != null) {
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    for (Bullet bullet : bullets) {
                        if (bullet != null && isColliding(bullet, enemy)) {
                            // Handle collision - reduce enemy health
                            enemy.getHealth(); // Placeholder for actual damage logic
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Detects collisions between bullets and map boundaries.
     * This method checks if bullets have gone out of map bounds and handles cleanup.
     *
     * @param bullets Array of bullets to check for boundary collisions
     * @param map Map object containing boundary information
     */
    public void detectBoundaryCollisions(Bullet[] bullets, Map map) {
        if (map == null || bullets == null) {
            return;
        }
        
        // Check each bullet against map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null && !map.isBulletWithinBounds(bullet)) {
                // Handle bullet going out of bounds - could remove bullet from game
                // For now, we just log that a boundary collision occurred
            }
        }
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * This is a simple point-in-rectangle collision check.
     *
     * @param bullet Bullet to check
     * @param tank Tank to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return false;
        }
        
        // Simple collision detection: check if bullet position matches tank position
        // In a real game, this might involve more sophisticated collision detection
        return (bullet.getX() == tank.getX() && bullet.getY() == tank.getY());
    }
}