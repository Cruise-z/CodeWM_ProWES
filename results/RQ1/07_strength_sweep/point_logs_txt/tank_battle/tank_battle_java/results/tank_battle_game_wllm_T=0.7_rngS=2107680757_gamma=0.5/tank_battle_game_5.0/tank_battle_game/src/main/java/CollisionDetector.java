/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Checks if a bullet collides with a tank.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    public boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet and tank occupy the same position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
    
    /**
     * Checks if a bullet collides with map boundaries.
     * 
     * @param bullet the bullet to check
     * @param boundaries the map boundaries rectangle
     * @return true if collision with boundaries occurs, false otherwise
     */
    public boolean isCollidingWithBoundary(Bullet bullet, Rectangle boundaries) {
        // Check if bullet position is outside map boundaries
        return bullet.getX() < boundaries.x || 
               bullet.getX() > boundaries.x + boundaries.width ||
               bullet.getY() < boundaries.y || 
               bullet.getY() > boundaries.y + boundaries.height;
    }
}