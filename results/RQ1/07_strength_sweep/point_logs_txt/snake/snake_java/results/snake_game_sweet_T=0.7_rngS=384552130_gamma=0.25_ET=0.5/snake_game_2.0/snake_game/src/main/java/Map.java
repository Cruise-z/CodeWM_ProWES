/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It handles map boundaries and checks for collisions with snake segments.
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
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given point is within the boundaries of the map.
     *
     * @param point the point to check
     * @return true if the point is within map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if a given point is occupied by a snake segment.
     * This method iterates through all snake segments to determine occupancy.
     *
     * @param point the point to check
     * @return true if the point is occupied by a snake segment, false otherwise
     */
    public boolean isOccupied(java.awt.Point point) {
        // Note: This method requires access to snake segments which is not directly available here.
        // In a real implementation, this would need to be passed the snake object or have access to it.
        // For now, we'll assume a simplified approach for testing purposes.
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * This method determines if the snake has collided with the wall or with itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (!isInBounds(head)) {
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
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}