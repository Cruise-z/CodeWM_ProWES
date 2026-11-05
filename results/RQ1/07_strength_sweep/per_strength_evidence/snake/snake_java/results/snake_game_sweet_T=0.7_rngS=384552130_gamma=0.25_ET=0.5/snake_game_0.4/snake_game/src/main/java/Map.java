/**
 * Map class represents the game map where snake moves and collisions are detected.
 * It handles boundary checking and collision detection with snake segments.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the given point is within the boundaries of the map.
     *
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < WIDTH && point.y >= 0 && point.y < HEIGHT;
    }
    
    /**
     * Checks if the snake has collided with the boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check if head collides with any body segment
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
}