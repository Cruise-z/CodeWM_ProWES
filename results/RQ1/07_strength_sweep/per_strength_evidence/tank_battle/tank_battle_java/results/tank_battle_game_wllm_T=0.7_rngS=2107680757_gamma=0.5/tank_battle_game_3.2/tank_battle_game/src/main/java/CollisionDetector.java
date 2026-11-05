/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    public boolean isColliding(Entity entity1, Entity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }

    /**
     * Checks if a bullet is out of map boundaries.
     *
     * @param bullet Bullet to check
     * @param boundaries Map boundaries as [x, y, width, height]
     * @return true if bullet is out of bounds, false otherwise
     */
    public boolean isOutOfBounds(Bullet bullet, int[] boundaries) {
        // Check if bullet is outside map boundaries
        return bullet.getX() < boundaries[0] ||
               bullet.getX() > boundaries[0] + boundaries[2] ||
               bullet.getY() < boundaries[1] ||
               bullet.getY() > boundaries[1] + boundaries[3];
    }
}