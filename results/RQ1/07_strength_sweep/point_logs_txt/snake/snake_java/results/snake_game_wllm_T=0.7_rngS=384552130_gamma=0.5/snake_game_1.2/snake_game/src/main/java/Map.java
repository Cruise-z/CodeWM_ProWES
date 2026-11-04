/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It handles map boundaries, snake occupation checking, and provides map dimensions.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Constructor initializes the game map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the game map with specified dimensions.
     * 
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if a given point is occupied by the snake.
     * 
     * @param point The point to check
     * @return true if the point is occupied by the snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point point) {
        // This method would typically check against the snake's segments
        // For now, we'll assume the snake's segments are accessible through a method
        // In a full implementation, this would need to receive the snake object or its segments
        // Since we don't have direct access to snake segments here, we'll leave this as a placeholder
        // In a real implementation, this would check the snake's segments against the provided point
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check self collision (excluding the head)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the game map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}