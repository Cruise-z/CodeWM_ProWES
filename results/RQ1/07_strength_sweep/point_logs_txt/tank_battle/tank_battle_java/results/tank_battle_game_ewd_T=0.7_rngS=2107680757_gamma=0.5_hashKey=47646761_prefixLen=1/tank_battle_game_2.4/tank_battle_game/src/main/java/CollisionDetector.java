/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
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
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // In a real implementation, we might mark the bullet as inactive here
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.setHealth(player.getHealth() - 10);
                // In a real implementation, we might mark the bullet as inactive here
            }
        }
    }
    
    /**
     * Checks if a bullet collides with map boundaries.
     * 
     * @param bullets Array of bullets to check
     * @param map The game map to check against
     */
    public void checkMapBoundaries(Bullet[] bullets, Map map) {
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            // Check if bullet is outside map boundaries
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // In a real implementation, we might mark the bullet as inactive here
            }
        }
    }
    
    /**
     * Helper method to determine if two game entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple circle-based collision detection
        // Assuming tank and bullet are represented by their centers
        int tankCenterX = tank.getX();
        int tankCenterY = tank.getY();
        int bulletCenterX = bullet.getX();
        int bulletCenterY = bullet.getY();
        
        // Calculate distance between centers
        int dx = tankCenterX - bulletCenterX;
        int dy = tankCenterY - bulletCenterY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume both entities have a radius of 10 for collision detection
        int collisionRadius = 10;
        int collisionRadiusSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionRadiusSquared;
    }
}