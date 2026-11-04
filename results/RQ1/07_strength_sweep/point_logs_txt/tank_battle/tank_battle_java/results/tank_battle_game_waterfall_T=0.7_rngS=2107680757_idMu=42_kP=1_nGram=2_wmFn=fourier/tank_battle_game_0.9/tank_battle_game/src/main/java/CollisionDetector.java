/**
 * CollisionDetector class handles collision detection between game entities.
 * This class provides methods to check if two entities are colliding.
 */
public class CollisionDetector {
    
    /**
     * Checks if two entities are colliding.
     * For simplicity, uses bounding box collision detection.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    public boolean isColliding(Entity entity1, Entity entity2) {
        // Get positions and sizes of both entities
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int width1 = entity1.getWidth();
        int height1 = entity1.getHeight();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int width2 = entity2.getWidth();
        int height2 = entity2.getHeight();
        
        // Check if rectangles overlap
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
}