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
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    // Handle collision (e.g., reduce health, remove bullet)
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision (e.g., reduce health, remove bullet)
                player.setHealth(player.getHealth() - 10);
            }
        }
    }
    
    /**
     * Detects boundary collisions between a tank and the map.
     * 
     * @param tank The tank to check for boundary collision
     * @param map The map to check against
     */
    public void detectBoundaryCollision(Tank tank, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside boundaries
        if (!boundaries.contains(tankX, tankY)) {
            // Handle boundary collision (e.g., stop movement, adjust position)
            // For simplicity, we'll just reset tank position to within bounds
            tank.setX(Math.max(0, Math.min(boundaries.width - 50, tankX)));
            tank.setY(Math.max(0, Math.min(boundaries.height - 50, tankY)));
        }
    }
    
    /**
     * Checks if two entities (bullet and tank) are colliding.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection using distance
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Define a simple collision radius
        int collisionRadius = 20;
        
        // Calculate distance between bullet and tank
        double dx = bulletX - tankX;
        double dy = bulletY - tankY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Return true if distance is less than collision radius
        return distance < collisionRadius;
    }
}