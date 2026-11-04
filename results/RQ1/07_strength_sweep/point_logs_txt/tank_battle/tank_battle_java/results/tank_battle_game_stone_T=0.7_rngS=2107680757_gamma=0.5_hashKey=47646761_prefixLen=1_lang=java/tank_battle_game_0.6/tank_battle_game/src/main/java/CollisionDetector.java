/**
 * CollisionDetector class handles collision detection between game entities.
 * This class provides methods to check if two entities are colliding.
 */
public class CollisionDetector {
    
    /**
     * Default constructor for CollisionDetector.
     * No initialization required for this pure rule class.
     */
    public CollisionDetector() {
        // Constructor intentionally left empty
    }
    
    /**
     * Detects if a bullet and a tank are colliding.
     * 
     * @param bullet the bullet to check collision with
     * @param tank the tank to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean isColliding(Bullet bullet, Tank tank) {
        // Simple circle-based collision detection
        // Assuming tank and bullet are represented as points for collision
        // Calculate distance between bullet and tank centers
        int tankCenterX = tank.getX();
        int tankCenterY = tank.getY();
        int bulletCenterX = bullet.getX();
        int bulletCenterY = bullet.getY();
        
        // For simplicity, we'll consider a collision if the distance is less than a threshold
        // In a real implementation, this would use more precise collision geometry
        int dx = tankCenterX - bulletCenterX;
        int dy = tankCenterY - bulletCenterY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both tank and bullet have a radius of 10 units for collision detection
        int collisionRadius = 10;
        int collisionRadiusSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionRadiusSquared;
    }
}