/**
 * Map class represents the game map defining boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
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
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor for the Map class.
     * Initializes the map with specified dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks for collisions between the snake and map boundaries or self.
     * Collision occurs when snake head goes out of map bounds or collides with itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
    }
    
    /**
     * Gets the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Sets the width of the map.
     * Used mainly for testing purposes.
     *
     * @param width The new width for the map
     */
    public void setWidth(int width) {
        this.width = width;
    }
    
    /**
     * Sets the height of the map.
     * Used mainly for testing purposes.
     *
     * @param height The new height for the map
     */
    public void setHeight(int height) {
        this.height = height;
    }
}