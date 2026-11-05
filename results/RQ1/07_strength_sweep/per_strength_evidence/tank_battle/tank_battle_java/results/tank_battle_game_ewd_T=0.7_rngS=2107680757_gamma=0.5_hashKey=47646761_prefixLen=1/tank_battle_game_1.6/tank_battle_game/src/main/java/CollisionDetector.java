/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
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
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            // Handle collision - reduce enemy health
                            enemy.health -= 10;
                        }
                    }
                }
                
                // Check collision with player tank
                if (player != null && player.getHealth() > 0) {
                    if (isColliding(bullet, player)) {
                        // Handle collision - reduce player health
                        player.health -= 10;
                    }
                }
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        Map.Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank != null && tank.getHealth() > 0) {
                int tankX = tank.getX();
                int tankY = tank.getY();
                
                // Check if tank is outside map boundaries
                if (tankX < boundaries.getX() || 
                    tankX > boundaries.getX() + boundaries.getWidth() ||
                    tankY < boundaries.getY() || 
                    tankY > boundaries.getY() + boundaries.getHeight()) {
                    // Handle boundary collision - reduce tank health
                    tank.health -= 5;
                }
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
        // Simple collision detection based on distance
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Calculate distance between bullet and tank
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Assume collision if distance is less than a threshold
        // This is a simplified collision detection
        return distance < 20; // Threshold for collision detection
    }
}