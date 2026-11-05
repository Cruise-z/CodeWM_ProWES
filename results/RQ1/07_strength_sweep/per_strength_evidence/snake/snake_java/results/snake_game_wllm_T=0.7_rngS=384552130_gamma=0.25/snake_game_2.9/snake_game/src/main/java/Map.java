/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It defines the boundaries of the game area and provides methods for collision detection.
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
     * @param width the width of the game map
     * @param height the height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given point is within the boundaries of the map.
     *
     * @param point the point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point point) {
        if (point == null) {
            return false;
        }
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks for collision between the snake and the map boundaries or itself.
     * This method checks if the snake's head is outside the map boundaries
     * or if it collides with itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        // Check if snake head is out of bounds
        java.awt.Point head = snake.getHead();
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check if snake collides with itself
        return snake.checkSelfCollision();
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
    
    /**
     * Sets the width of the game map.
     *
     * @param width the new width of the map
     */
    public void setWidth(int width) {
        this.width = width;
    }
    
    /**
     * Sets the height of the game map.
     *
     * @param height the new height of the map
     */
    public void setHeight(int height) {
        this.height = height;
    }
}