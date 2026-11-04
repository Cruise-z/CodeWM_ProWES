/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Checks if two game entities are colliding.
     * This method determines whether two entities overlap based on their positions.
     * 
     * @param entity1 First game entity to check
     * @param entity2 Second game entity to check
     * @return true if entities are colliding, false otherwise
     */
    public boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Check if entities are null
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Get positions of both entities
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Simple distance-based collision detection
        // Calculate the squared distance between the centers of the entities
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Define collision radius (half the size of the smallest entity)
        // For simplicity, we assume a fixed collision radius
        int collisionRadius = 25; // Adjust based on actual entity sizes
        
        // Compare squared distances to avoid expensive square root calculation
        return distanceSquared <= (collisionRadius * collisionRadius);
    }
    
    /**
     * Checks if a bullet is colliding with a tank.
     * This specialized method handles bullet-tank collision detection.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if bullet and tank are colliding, false otherwise
     */
    public boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return false;
        }
        
        // Get positions of bullet and tank
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple collision detection using distance
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Define collision radius (adjust based on actual bullet/tank size)
        int collisionRadius = 20;
        
        return distanceSquared <= (collisionRadius * collisionRadius);
    }
    
    /**
     * Checks if a bullet is colliding with the game map boundaries.
     * This method handles bullet-out-of-bounds detection.
     * 
     * @param bullet The bullet to check
     * @param map The game map
     * @return true if bullet is colliding with map boundaries, false otherwise
     */
    public boolean isColliding(Bullet bullet, Map map) {
        if (bullet == null || map == null) {
            return false;
        }
        
        // Get bullet position
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Get map boundaries
        Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet is outside the map boundaries
        return !boundaries.contains(bulletX, bulletY);
    }
}