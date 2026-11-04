/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about the map dimensions.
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
     * Checks if the given position is within the map boundaries.
     * 
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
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
            if (segments.get(i).equals(head)) {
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
    
    /**
     * Gets all snake segments for collision checking.
     * 
     * @return A list of Point objects representing the snake segments
     */
    public java.util.List<java.awt.Point> getSnakeSegments() {
        // This method would typically be called from Food class
        // For now, we'll leave it as a placeholder
        // In a full implementation, this would be provided by the Game class
        return new java.util.ArrayList<>();
    }
}