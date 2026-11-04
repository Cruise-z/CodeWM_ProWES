/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between a bullet and game entities.
     * 
     * @param bullet the bullet to check for collisions
     * @param targets the array of target entities to check against
     * @param map the game map for boundary checks
     */
    public void detectCollisions(Bullet bullet, Tank[] targets, Map map) {
        // Check if bullet is out of bounds
        if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
            return;
        }
        
        // Check collision with each target
        for (Tank target : targets) {
            if (target != null && !target.isDestroyed()) {
                // Simple distance-based collision detection
                int deltaX = bullet.getX() - target.getX();
                int deltaY = bullet.getY() - target.getY();
                int distanceSquared = deltaX * deltaX + deltaY * deltaY;
                
                // Assume tank has a radius of 20 for collision detection
                int collisionRadius = 20;
                if (distanceSquared < collisionRadius * collisionRadius) {
                    // Collision detected - apply damage to target
                    target.takeDamage(25);
                }
            }
        }
    }
}