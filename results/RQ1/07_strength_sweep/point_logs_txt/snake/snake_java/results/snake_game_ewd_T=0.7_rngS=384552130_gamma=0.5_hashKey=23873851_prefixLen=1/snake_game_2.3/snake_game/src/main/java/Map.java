/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about the game boundaries.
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
     * @param width The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the given position is within the bounds of the map.
     *
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point position) {
        if (position == null) {
            return false;
        }
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or the snake itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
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
        return snake.collidesWithSelf();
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