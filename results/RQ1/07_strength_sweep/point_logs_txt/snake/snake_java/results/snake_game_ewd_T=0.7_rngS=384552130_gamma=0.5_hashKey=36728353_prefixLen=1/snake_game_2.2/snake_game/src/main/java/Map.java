/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides functionality for checking collisions between the snake and map boundaries.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** The default height of the game map */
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
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check if snake head is outside map boundaries
        java.awt.Point head = snake.getHead();
        if (head == null) {
            return true; // No head means invalid state
        }
        
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true; // Collision with boundary
        }
        
        // Check if snake collides with itself
        if (snake.checkSelfCollision()) {
            return true; // Collision with self
        }
        
        return false; // No collision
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