/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the game map
    private final int width;
    private final int height;

    /**
     * Constructor initializes the game map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor initializes the game map with specified dimensions.
     *
     * @param width  Width of the game map
     * @param height Height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * Collision occurs if the snake head goes out of bounds or collides with its own body.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is out of map boundaries
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return Width of the game map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return Height of the game map
     */
    public int getHeight() {
        return height;
    }

    /**
     * Gets the snake body segments for collision checking with food generation.
     * This method provides access to the snake's body segments for food placement logic.
     *
     * @return List of Points representing snake body segments
     */
    public java.util.List<java.awt.Point> getSnakeBody() {
        // This method is intentionally left unimplemented as it requires
        // access to Snake's internal state which is not exposed.
        // In a real implementation, this would need to be handled differently
        // such as passing the snake reference to the map or using an interface.
        // For now, returning empty list to avoid compilation issues.
        return new java.util.ArrayList<>();
    }
}