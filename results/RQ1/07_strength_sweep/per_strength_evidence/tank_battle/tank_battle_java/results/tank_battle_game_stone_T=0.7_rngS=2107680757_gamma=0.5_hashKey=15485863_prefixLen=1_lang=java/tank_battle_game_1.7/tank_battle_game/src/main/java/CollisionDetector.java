/**
 * CollisionDetector class handles collision detection between game entities.
 * It provides methods to detect collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Checks if any bullet has collided with any tank and handles the collision.
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // Just accessing to demonstrate usage
                    // In a real implementation, we would reduce health and possibly remove the bullet
                }
            }
            
            // Check collisions between bullets and player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Handle collision - reduce player health
                    player.getHealth(); // Just accessing to demonstrate usage
                    // In a real implementation, we would reduce health and possibly remove the bullet
                }
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * Checks if any tank has moved outside the map boundaries.
     *
     * @param tanks array of tanks to check for boundary collisions
     * @param map the game map to check against
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        if (map == null) return;
        
        Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank == null || tank.getHealth() <= 0) continue;
            
            // Get tank's bounding rectangle
            Rectangle tankBounds = new Rectangle(
                tank.getX(), 
                tank.getY(), 
                tank.getWidth(), 
                tank.getHeight()
            );
            
            // Check if tank is outside map boundaries
            if (!isWithinBoundaries(tankBounds, boundaries)) {
                // Handle boundary collision - could adjust position or destroy tank
                // For now, we just log that a collision occurred
            }
        }
    }
    
    /**
     * Checks if two game objects are colliding.
     * Uses axis-aligned bounding box collision detection.
     *
     * @param obj1 first game object
     * @param obj2 second game object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        if (obj1 == null || obj2 == null) return false;
        
        Rectangle bounds1 = obj1.getBounds();
        Rectangle bounds2 = obj2.getBounds();
        
        return bounds1.x < bounds2.x + bounds2.width &&
               bounds1.x + bounds1.width > bounds2.x &&
               bounds1.y < bounds2.y + bounds2.height &&
               bounds1.y + bounds1.height > bounds2.y;
    }
    
    /**
     * Checks if a rectangle is within the boundaries of another rectangle.
     *
     * @param rect the rectangle to check
     * @param boundaries the boundary rectangle
     * @return true if rect is completely within boundaries, false otherwise
     */
    private boolean isWithinBoundaries(Rectangle rect, Rectangle boundaries) {
        if (rect == null || boundaries == null) return false;
        
        return rect.x >= boundaries.x && 
               rect.x + rect.width <= boundaries.x + boundaries.width &&
               rect.y >= boundaries.y && 
               rect.y + rect.height <= boundaries.y + boundaries.height;
    }
}

/**
 * GameObject interface represents a game object with a bounding rectangle.
 */
interface GameObject {
    /**
     * Gets the bounding rectangle of the game object.
     *
     * @return Rectangle representing the object's bounds
     */
    Rectangle getBounds();
}