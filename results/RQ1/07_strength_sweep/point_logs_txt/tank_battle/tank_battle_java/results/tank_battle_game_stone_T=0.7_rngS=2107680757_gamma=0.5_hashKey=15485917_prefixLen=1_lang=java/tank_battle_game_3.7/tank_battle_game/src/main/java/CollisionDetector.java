/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            // Handle collision - reduce enemy health
                            enemy.getHealth(); // This is just to access the health field
                            // In a real implementation, we would reduce enemy health here
                        }
                    }
                }
                
                // Check collision with player tank
                if (player != null && player.getHealth() > 0) {
                    if (isColliding(bullet, player)) {
                        // Handle collision - reduce player health
                        player.getHealth(); // This is just to access the health field
                        // In a real implementation, we would reduce player health here
                    }
                }
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * 
     * @param tanks array of tanks to check for boundary collisions
     * @param map the game map to check against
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
                    // Handle boundary collision
                    // In a real implementation, we would adjust tank position or remove it
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on position
        // In a real implementation, this would consider the size of the entities
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Define a simple collision threshold (e.g., 10 pixels)
        int collisionThreshold = 10;
        
        // Calculate distance between bullet and tank
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Check if distance is less than collision threshold
        return distanceSquared < collisionThreshold * collisionThreshold;
    }
}