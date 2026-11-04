/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements pure rules for detecting collisions between bullets and tanks,
 * as well as checking boundary collisions.
 */
public class CollisionDetector {
    
    /**
     * Check if two game entities are colliding.
     * This is a simple implementation assuming rectangular collision areas.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    public boolean isColliding(GameEntity entity1, GameEntity entity2) {
        int[] pos1 = entity1.getPosition();
        int[] pos2 = entity2.getPosition();
        
        // Simple distance-based collision detection
        int dx = pos1[0] - pos2[0];
        int dy = pos1[1] - pos2[1];
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both entities have a radius of 20 for collision detection
        int collisionRadius = 20;
        return distanceSquared < (collisionRadius * collisionRadius);
    }
    
    /**
     * Check if a tank collides with map boundaries.
     * 
     * @param tank the tank to check
     * @param boundaries the map boundaries
     */
    public void checkBoundaryCollision(Tank tank, Map.Rectangle boundaries) {
        int[] tankPos = tank.getPosition();
        int tankX = tankPos[0];
        int tankY = tankPos[1];
        
        // Check if tank is outside boundaries
        if (tankX < boundaries.x) {
            tank.setPosition(boundaries.x, tankY);
        } else if (tankX > boundaries.x + boundaries.width) {
            tank.setPosition(boundaries.x + boundaries.width, tankY);
        }
        
        if (tankY < boundaries.y) {
            tank.setPosition(tankX, boundaries.y);
        } else if (tankY > boundaries.y + boundaries.height) {
            tank.setPosition(tankX, boundaries.y + boundaries.height);
        }
    }
    
    /**
     * Interface for game entities that can be checked for collisions.
     * This interface ensures consistent behavior across different game entities.
     */
    public interface GameEntity {
        /**
         * Get the position of the entity.
         * 
         * @return an array containing [x, y] coordinates
         */
        int[] getPosition();
    }
}