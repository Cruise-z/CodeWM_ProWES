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
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake collides with the boundaries of the map.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs with map boundaries, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position head = snake.getHeadPosition();
        
        // Check if head is outside the map boundaries
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check if head collides with any body segment
        for (Snake.Position segment : snake.getBodySegments()) {
            if (head.equals(segment)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the map.
     *
     * @return Width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return Height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the body segments of the snake.
     * Note: This method is provided for collision detection purposes.
     *
     * @return List of body segment positions
     */
    public java.util.List<Snake.Position> getBodySegments(Snake snake) {
        return snake.getBodySegments();
    }
}