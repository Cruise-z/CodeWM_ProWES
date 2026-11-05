/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets Array of bullets in the game
     * @param enemies Array of enemy tanks
     * @param player Player tank
     * @param map Game map boundaries
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits map boundary
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet when it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null enemies
                if (enemy == null) {
                    continue;
                }
                
                // Check if bullet hits enemy tank
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * 
     * @param tank The tank to check collision with
     * @param bullet The bullet to check collision with
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple circle-based collision detection
        int tankCenterX = tank.getX() + 20; // Assuming tank size is 40x40
        int tankCenterY = tank.getY() + 20;
        int bulletCenterX = bullet.getX();
        int bulletCenterY = bullet.getY();
        
        // Calculate distance between centers
        int dx = tankCenterX - bulletCenterX;
        int dy = tankCenterY - bulletCenterY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Collision occurs if distance is less than sum of radii
        // Tank radius = 20, Bullet radius = 2.5
        int radiusSum = 20 + 2;
        return distanceSquared <= radiusSum * radiusSum;
    }
}