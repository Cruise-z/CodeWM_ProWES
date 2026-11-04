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
     * Checks for collisions between the snake and the map boundaries or itself.
     * This method determines if the snake has hit a wall or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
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