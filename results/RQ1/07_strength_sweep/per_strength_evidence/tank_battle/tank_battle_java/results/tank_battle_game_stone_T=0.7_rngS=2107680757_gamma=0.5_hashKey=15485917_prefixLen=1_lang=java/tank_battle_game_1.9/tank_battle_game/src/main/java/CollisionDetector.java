/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions and handles appropriate responses.
     *
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player  the player tank
     * @param map     the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check bullet collisions with map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            // Check if bullet is out of map bounds
            if (bullet.getX() < boundaries.getX() || 
                bullet.getX() > boundaries.getX() + boundaries.getWidth() ||
                bullet.getY() < boundaries.getY() || 
                bullet.getY() > boundaries.getY() + boundaries.getHeight()) {
                // Remove bullet from array (simplified removal)
                // In a real implementation, this would require array manipulation
                continue;
            }
        }
        
        // Check bullet collisions with enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    // Handle hit - reduce enemy health
                    enemy.getHealth(); // This would actually reduce health in a full implementation
                    // Remove bullet from array (simplified)
                    continue;
                }
            }
        }
        
        // Check bullet collisions with player tank
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (isColliding(bullet, player)) {
                // Handle hit - reduce player health
                player.getHealth(); // This would actually reduce health in a full implementation
                // Remove bullet from array (simplified)
                continue;
            }
        }
    }
    
    /**
     * Check if two game entities are colliding.
     * This is a simplified collision detection method.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Tank entity2) {
        // Simplified collision detection - check if positions are close enough
        // In a real implementation, this would use proper bounding box intersection
        int distanceX = Math.abs(entity1.getX() - entity2.getX());
        int distanceY = Math.abs(entity1.getY() - entity2.getY());
        
        // Assuming tanks have a radius for collision detection
        int collisionRadius = 20; // Arbitrary collision radius
        
        return distanceX < collisionRadius && distanceY < collisionRadius;
    }
    
    /**
     * Check if a bullet and tank are colliding.
     * This method provides specific collision detection for bullets and tanks.
     *
     * @param bullet the bullet entity
     * @param tank   the tank entity
     * @return true if bullet and tank are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simplified collision detection - check if bullet position matches tank position
        // In a real implementation, this would use proper bounding box intersection
        int distanceX = Math.abs(bullet.getX() - tank.getX());
        int distanceY = Math.abs(bullet.getY() - tank.getY());
        
        // Assuming a small collision area for bullet-tank interaction
        int collisionRadius = 15; // Arbitrary collision radius
        
        return distanceX < collisionRadius && distanceY < collisionRadius;
    }
}