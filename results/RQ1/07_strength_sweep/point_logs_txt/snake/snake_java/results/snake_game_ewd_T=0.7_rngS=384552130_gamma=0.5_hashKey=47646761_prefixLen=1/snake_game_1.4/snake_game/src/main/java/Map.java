/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It handles boundary checking and collision detection for the snake.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the map
    private final int width;
    private final int height;

    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if the snake has collided with the boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position head = snake.getHeadPosition();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (excluding the head)
        for (int i = 0; i < snake.getBodySegments().size(); i++) {
            Snake.Position segment = snake.getBodySegments().get(i);
            if (head.equals(segment)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Returns the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Returns the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Returns the body segments of the snake.
     * This method is needed for collision detection.
     *
     * @return List of body segments
     */
    public java.util.List<Snake.Position> getBodySegments() {
        // Note: This is a workaround to access snake's body segments.
        // In a better design, we might pass the body segments directly
        // or have a more direct way to access them.
        return new java.util.ArrayList<>();
    }
}