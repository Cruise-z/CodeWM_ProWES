/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements pure rules for detecting collisions between bullets and tanks.
 */
public class CollisionDetector {
    
    /**
     * Detects if a bullet collides with a tank.
     * Uses simple bounding box collision detection.
     *
     * @param bullet the bullet to check collision for
     * @param tank the tank to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean isColliding(Bullet bullet, Tank tank) {
        // Define collision thresholds (simple bounding box approach)
        final int COLLISION_THRESHOLD = 20;
        
        // Calculate distance between bullet and tank centers
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple Euclidean distance calculation
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision threshold to avoid sqrt operation
        return distanceSquared <= COLLISION_THRESHOLD * COLLISION_THRESHOLD;
    }
}