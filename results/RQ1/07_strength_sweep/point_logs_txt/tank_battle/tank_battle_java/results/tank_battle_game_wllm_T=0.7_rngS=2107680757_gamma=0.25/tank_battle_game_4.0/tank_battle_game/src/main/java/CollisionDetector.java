/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Checks if two entities (tank or bullet) are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    public boolean isColliding(Entity entity1, Entity entity2) {
        // Simple circle-based collision detection
        // Calculate distance between centers
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with sum of radii squared (assuming both entities have radius 20)
        int radiusSum = 20 + 20; // Each entity has radius 20
        return distanceSquared <= radiusSum * radiusSum;
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank The tank to check
     * @param boundaries The map boundaries rectangle
     */
    public void checkBoundaryCollision(Tank tank, Map.Rectangle boundaries) {
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get boundary dimensions
        int boundaryX = boundaries.getX();
        int boundaryY = boundaries.getY();
        int boundaryWidth = boundaries.getWidth();
        int boundaryHeight = boundaries.getHeight();
        
        // Check left boundary
        if (tankX < boundaryX) {
            tank.setX(boundaryX);
        }
        
        // Check right boundary
        if (tankX > boundaryWidth - 40) { // Assuming tank width is 40
            tank.setX(boundaryWidth - 40);
        }
        
        // Check top boundary
        if (tankY < boundaryY) {
            tank.setY(boundaryY);
        }
        
        // Check bottom boundary
        if (tankY > boundaryHeight - 40) { // Assuming tank height is 40
            tank.setY(boundaryHeight - 40);
        }
    }
    
    /**
     * Interface for entities that can be checked for collision.
     * This interface is used to ensure consistent behavior across different entities.
     */
    public interface Entity {
        /**
         * Gets the x coordinate of the entity.
         * 
         * @return The x coordinate
         */
        int getX();
        
        /**
         * Gets the y coordinate of the entity.
         * 
         * @return The y coordinate
         */
        int getY();
    }
}