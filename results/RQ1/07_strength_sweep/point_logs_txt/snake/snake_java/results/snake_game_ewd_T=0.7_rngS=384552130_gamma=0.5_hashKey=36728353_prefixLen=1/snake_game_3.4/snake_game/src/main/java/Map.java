/**
 * Map class represents the game map where all elements exist.
 * It handles map boundaries and collision detection.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The default width of the map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** The default height of the map */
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
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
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
        
        // Check if snake head hits the boundary
        java.awt.Point head = snake.getHead();
        if (head == null) {
            return true;
        }
        
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check if snake collides with itself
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
     * Gets the snake body for food generation validation.
     *
     * @return A list of Points representing the snake body
     */
    public java.util.List<java.awt.Point> getSnakeBody() {
        // This method is needed for food generation validation
        // In a real implementation, this would probably come from the Game class
        // For now, returning an empty list as we don't have direct access to snake body here
        return new java.util.ArrayList<>();
    }
}