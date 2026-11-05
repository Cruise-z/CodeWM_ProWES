/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between bullets and tanks (both player and enemies).
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player  the player tank
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and player tank
        checkBulletTankCollisions(bullets, player);
        
        // Check collisions between bullets and enemy tanks
        for (Tank enemy : enemies) {
            checkBulletTankCollisions(bullets, enemy);
        }
    }
    
    /**
     * Check collisions between bullets and a specific tank.
     * 
     * @param bullets array of bullets in the game
     * @param tank    the tank to check collisions against
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank tank) {
        if (tank == null || tank.getHealth() <= 0) {
            return;
        }
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Simple bounding box collision detection
            if (isColliding(bullet, tank)) {
                // Handle collision (e.g., reduce tank health)
                tank.takeDamage(10); // Assuming 10 damage per hit
            }
        }
    }
    
    /**
     * Check if a bullet and tank are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank   the tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple distance-based collision detection
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Define a simple collision radius
        int collisionRadius = 15;
        
        // Calculate distance between bullet and tank
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision radius to avoid sqrt calculation
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Check collisions between bullets and map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param map     the game map
     */
    public void checkMapBoundaries(Bullet[] bullets, Map map) {
        if (map == null) {
            return;
        }
        
        Map.Rectangle boundaries = map.getBoundaries();
        int mapWidth = boundaries.getWidth();
        int mapHeight = boundaries.getHeight();
        
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is outside map boundaries
            if (bulletX < 0 || bulletX > mapWidth || bulletY < 0 || bulletY > mapHeight) {
                // Remove bullet from game (mark as null)
                bullets[i] = null;
            }
        }
    }
}