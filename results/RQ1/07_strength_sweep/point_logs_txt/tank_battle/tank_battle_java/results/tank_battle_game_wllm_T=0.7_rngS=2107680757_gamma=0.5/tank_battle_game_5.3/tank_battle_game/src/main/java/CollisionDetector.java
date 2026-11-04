/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Checks if a bullet collides with a tank.
     * 
     * @param bullet The bullet to check collision for
     * @param tank The tank to check collision with
     * @return true if collision occurs, false otherwise
     */
    public boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet and tank occupy the same position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
    
    /**
     * Checks if a bullet collides with map boundaries.
     * 
     * @param bullet The bullet to check collision for
     * @param boundaries The map boundaries rectangle
     * @return true if collision with boundaries occurs, false otherwise
     */
    public boolean isCollidingWithBoundary(Bullet bullet, Rectangle boundaries) {
        // Check if bullet is outside the map boundaries
        return bullet.getX() < boundaries.x || 
               bullet.getX() > boundaries.x + boundaries.width ||
               bullet.getY() < boundaries.y || 
               bullet.getY() > boundaries.y + boundaries.height;
    }
}