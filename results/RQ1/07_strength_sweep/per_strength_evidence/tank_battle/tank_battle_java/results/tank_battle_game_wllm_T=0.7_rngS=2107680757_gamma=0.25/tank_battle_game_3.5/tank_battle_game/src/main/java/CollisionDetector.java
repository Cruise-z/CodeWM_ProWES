/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Checks if two game entities are colliding.
     * This is a simplified collision detection method using bounding box comparison.
     * 
     * @param entity1 First game entity (e.g., Tank, Bullet)
     * @param entity2 Second game entity (e.g., Tank, Bullet, Map boundary)
     * @return true if entities are colliding, false otherwise
     */
    public boolean isColliding(Object entity1, Object entity2) {
        // Handle collision between Tank and Tank
        if (entity1 instanceof Tank && entity2 instanceof Tank) {
            Tank t1 = (Tank) entity1;
            Tank t2 = (Tank) entity2;
            return isColliding(t1.getX(), t1.getY(), 50, 50, t2.getX(), t2.getY(), 50, 50);
        }
        
        // Handle collision between Bullet and Tank
        if (entity1 instanceof Bullet && entity2 instanceof Tank) {
            Bullet b = (Bullet) entity1;
            Tank t = (Tank) entity2;
            return isColliding(b.getX(), b.getY(), 10, 10, t.getX(), t.getY(), 50, 50);
        }
        
        // Handle collision between Tank and Bullet
        if (entity1 instanceof Tank && entity2 instanceof Bullet) {
            Tank t = (Tank) entity1;
            Bullet b = (Bullet) entity2;
            return isColliding(t.getX(), t.getY(), 50, 50, b.getX(), b.getY(), 10, 10);
        }
        
        // Handle collision between Bullet and Map boundaries
        if (entity1 instanceof Bullet && entity2 instanceof Map) {
            Bullet b = (Bullet) entity1;
            Map m = (Map) entity2;
            return b.getX() < 0 || b.getX() > m.getWidth() || b.getY() < 0 || b.getY() > m.getHeight();
        }
        
        // Handle collision between Tank and Map boundaries
        if (entity1 instanceof Tank && entity2 instanceof Map) {
            Tank t = (Tank) entity1;
            Map m = (Map) entity2;
            return t.getX() < 0 || t.getX() > m.getWidth() - 50 || t.getY() < 0 || t.getY() > m.getHeight() - 50;
        }
        
        return false;
    }
    
    /**
     * Helper method to check if two rectangles are colliding.
     * This uses axis-aligned bounding box (AABB) collision detection.
     * 
     * @param x1 X coordinate of first rectangle
     * @param y1 Y coordinate of first rectangle
     * @param width1 Width of first rectangle
     * @param height1 Height of first rectangle
     * @param x2 X coordinate of second rectangle
     * @param y2 Y coordinate of second rectangle
     * @param width2 Width of second rectangle
     * @param height2 Height of second rectangle
     * @return true if rectangles are colliding, false otherwise
     */
    private boolean isColliding(int x1, int y1, int width1, int height1, int x2, int y2, int width2, int height2) {
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
}