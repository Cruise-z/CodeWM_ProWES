/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles map dimensions and collision detection with snake segments.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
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
    public boolean isValidPosition(java.awt.Point point) {
        if (point == null) {
            return false;
        }
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks for collision between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        // Check if snake head hits the boundary
        java.awt.Point head = snake.getHead();
        if (!isValidPosition(head)) {
            return true;
        }
        
        // Check if snake head collides with its own body
        java.util.List<java.awt.Point> segments = snake.getSegments();
        if (segments.size() <= 1) {
            return false;
        }
        
        // Skip the head and check the rest of the segments
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given point collides with any snake segment.
     * 
     * @param point The point to check for collision
     * @return true if the point collides with any snake segment, false otherwise
     */
    public boolean isCollisionWithSnake(java.awt.Point point) {
        // This method is intended to be called from Food.generate()
        // For now, we'll leave it unimplemented as the actual implementation
        // would require access to snake segments which isn't provided here
        // In a full implementation, this would check against the current snake segments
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