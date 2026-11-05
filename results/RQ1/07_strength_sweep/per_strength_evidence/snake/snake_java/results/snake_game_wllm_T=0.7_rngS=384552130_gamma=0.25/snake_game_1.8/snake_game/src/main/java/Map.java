/**
 * Map class represents the game map where snake moves and collisions are detected.
 * This class handles map boundaries and collision detection logic.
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
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for Map class with specified dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the given point is within the boundaries of the map.
     *
     * @param point the point to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check self collision (skip the head when checking)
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
        return this.width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return this.height;
    }
}