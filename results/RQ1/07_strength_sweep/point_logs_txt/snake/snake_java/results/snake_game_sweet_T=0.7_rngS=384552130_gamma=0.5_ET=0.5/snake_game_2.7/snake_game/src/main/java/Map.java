/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles map dimensions and collision detection with snake segments.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Constructs a new Map instance with default dimensions.
     * Initializes the game map with default width and height.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructs a new Map instance with specified dimensions.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the given point is within the map boundaries.
     * 
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point point) {
        if (point == null) {
            return false;
        }
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if the given point collides with any snake segment.
     * 
     * @param point The point to check for collision
     * @return true if the point collides with a snake segment, false otherwise
     */
    public boolean isCollisionWithSnake(java.awt.Point point) {
        // This method would typically take a Snake parameter to check against its segments
        // Since we don't have direct access to Snake here, this is a placeholder
        // In a full implementation, this would be called with the actual snake
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        // Get the head of the snake
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of bounds
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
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
     * @return The width of the game map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return The height of the game map
     */
    public int getHeight() {
        return height;
    }
}