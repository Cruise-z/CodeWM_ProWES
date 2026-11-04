/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles map dimensions and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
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
     * Constructor for the Map class with specified dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given point collides with the map boundaries or snake.
     * This method determines if the snake has hit the wall or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= this.width || head.y < 0 || head.y >= this.height) {
            return true;
        }
        
        // Check self collision (skip the head)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given point collides with any snake segment.
     * This method is used to ensure food doesn't spawn on top of the snake.
     *
     * @param point The point to check for collision
     * @return true if collision occurs, false otherwise
     */
    public boolean isCollision(java.awt.Point point) {
        if (point == null) {
            return false;
        }
        
        // We don't have direct access to snake segments here,
        // so we assume no collision for now.
        // In a full implementation, this would check against snake segments.
        return false;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return this.height;
    }
}